"""Build and run an isolated JPMS consumer on Linux using Maven 4 and GraalVM 25."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import platform
import subprocess
import tempfile
import xml.etree.ElementTree as ET

HERE = Path(__file__).resolve().parent
VERSION = "2.8.0-SNAPSHOT"


def checksum(path):
    with path.open("rb") as stream:
        return hashlib.file_digest(stream, "sha256").hexdigest()


def run_case(name, output):
    case = json.loads((HERE / "cases.json").read_text())[name]
    work = Path(tempfile.mkdtemp(prefix=name + "-", dir=output))
    libs = work / "lib"
    model = ET.Element("project", xmlns="http://maven.apache.org/POM/4.0.0")
    for tag, value in [("modelVersion", "4.0.0"), ("groupId", "com.guicedee.verification"),
                       ("artifactId", name), ("version", "1")]:
        ET.SubElement(model, tag).text = value
    deps = ET.SubElement(model, "dependencies")
    for coord in case["artifacts"]:
        parts = coord.split(":")
        group, artifact, version = parts if len(parts) == 3 else ("com.guicedee.services", coord, VERSION)
        dep = ET.SubElement(deps, "dependency")
        for tag, value in [("groupId", group), ("artifactId", artifact), ("version", version)]:
            ET.SubElement(dep, tag).text = value
    ET.ElementTree(model).write(work / "pom.xml", encoding="utf-8")
    subprocess.run(["mvn", "-B", "-ntp", "org.apache.maven.plugins:maven-dependency-plugin:3.11.0:copy-dependencies",
                    "-DincludeScope=runtime", "-DoutputDirectory=" + str(libs)], cwd=work, check=True)
    java = Path(os.environ["JAVA_HOME"]) / "bin"
    module = "verification." + name
    descriptor = work / "module-info.java"
    requires = "requires static" if case.get("compileOnly") else "requires"
    directives = [f"    {requires} {m};" for m in case["modules"]]
    directives.extend("    uses " + service + ";" for service in case.get("uses", []))
    if case.get("openTo"):
        directives.append("    opens verification to " + ", ".join(case["openTo"]) + ";")
    descriptor.write_text("module " + module + " {\n" + "\n".join(directives) + "\n}\n")
    classes = work / "classes"
    source = HERE / (case["main"] + ".java")
    processing = ["-proc:none"]
    if processor := case.get("processor"):
        processor_dir = work / "processor"
        subprocess.run(["mvn", "-B", "-ntp", "org.apache.maven.plugins:maven-dependency-plugin:3.11.0:copy",
                        "-Dartifact=" + processor, "-DoutputDirectory=" + str(processor_dir)], cwd=work, check=True)
        processor_jar, = processor_dir.glob("*.jar")
        processing = ["-proc:full", "--processor-path", processor_jar]
    subprocess.run([java / "javac", *processing, "--module-path", libs, "-d", classes, descriptor, source,
                    *(HERE / helper for helper in case.get("sources", []))], check=True)
    jars = sorted(libs.glob("*.jar"))
    if case.get("compileOnly"):
        provider = work / (name + "-provider.jar")
        subprocess.run([java / "jar", "--create", "--file", provider, "-C", classes, "."], check=True)
        descriptor_text = subprocess.check_output([java / "jar", "--describe-module", "--file", provider], text=True)
        if any("requires " + m + " static" not in descriptor_text for m in case["modules"]):
            raise RuntimeError("Provider lost its compile-only module dependency")
        contents = subprocess.check_output([java / "jar", "tf", provider], text=True).splitlines()
        if any(entry.endswith((".jar", ".class")) and entry not in
               {"module-info.class", "verification/" + case["main"] + ".class"} for entry in contents):
            raise RuntimeError("Unexpected dependency in the provider JAR")
        receipt = dict(consumer=name, role="compile-only", sourceSha256=checksum(source),
                       artifactSha256=checksum(provider), descriptor=descriptor_text,
                       modules={jar.name: checksum(jar) for jar in jars})
        (work / "receipt.json").write_text(json.dumps(receipt, indent=2) + "\n")
        print(work / "receipt.json", flush=True)
        return
    modulepath = os.pathsep.join(map(str, [classes, *jars]))
    entry = module + "/verification." + case["main"]
    trace = work / "metadata"
    binary = work / name
    marker = name + " OK"
    observed = {}
    for mode, command in [("jvm", [java / "java", "-agentlib:native-image-agent=config-output-dir=" + str(trace),
                                   "--module-path", modulepath, "-m", entry]), ("native", [binary])]:
        if mode == "native":
            if case.get("resources"):
                metadata = trace / "reachability-metadata.json"
                data = json.loads(metadata.read_text())
                data.setdefault("resources", []).extend(case["resources"])
                metadata.write_text(json.dumps(data))
            subprocess.run([java / "native-image", "--no-fallback", "-Ob", "-J-Xmx5g", "--parallelism=4",
                            *case.get("nativeArgs", []), "-H:ConfigurationFileDirectories=" + str(trace), "--module-path", modulepath,
                            "-m", entry, "-o", binary], cwd=work, check=True)
        result = subprocess.run(command, cwd=work, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, timeout=90)
        (work / (mode + ".log")).write_text(result.stdout)
        print(result.stdout, flush=True)
        result.check_returncode()
        if marker not in result.stdout.splitlines():
            raise RuntimeError(f"{name} {mode} did not complete its assertions")
        observed[mode] = marker
    receipt = dict(consumer=name, sourceSha256=checksum(source), platform=platform.platform(),
                   architecture=platform.machine(), main=entry, observed=observed, nativeSha256=checksum(binary),
                   modules={jar.name: checksum(jar) for jar in jars})
    (work / "receipt.json").write_text(json.dumps(receipt, indent=2) + "\n")
    print(work / "receipt.json", flush=True)


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("case", choices=json.loads((HERE / "cases.json").read_text()))
    parser.add_argument("--output", required=True, type=Path)
    args = parser.parse_args()
    args.output.mkdir(parents=True, exist_ok=True)
    run_case(args.case, args.output.resolve())
