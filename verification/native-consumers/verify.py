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
VERSION = "2.7.0-SNAPSHOT"


def checksum(path):
    with path.open("rb") as stream:
        return hashlib.file_digest(stream, "sha256").hexdigest()


def run_case(name, output):
    case = json.loads((HERE / "cases.json").read_text())[name]
    work = Path(tempfile.mkdtemp(prefix=name + "-", dir=output))
    libs = work / "lib"
    model = ET.Element("project", xmlns="http://maven.apache.org/POM/4.0.0")
    for tag, value in [("modelVersion", "4.0.0"), ("groupId", "guiced.net.verification"),
                       ("artifactId", name), ("version", "1")]:
        ET.SubElement(model, tag).text = value
    deps = ET.SubElement(model, "dependencies")
    for coord in case["artifacts"]:
        parts = coord.split(":")
        group, artifact, version = parts if len(parts) == 3 else ("guiced.net.services", coord, VERSION)
        dep = ET.SubElement(deps, "dependency")
        for tag, value in [("groupId", group), ("artifactId", artifact), ("version", version)]:
            ET.SubElement(dep, tag).text = value
    ET.ElementTree(model).write(work / "pom.xml", encoding="utf-8")
    subprocess.run(["mvn", "-B", "-ntp", "org.apache.maven.plugins:maven-dependency-plugin:3.11.0:copy-dependencies",
                    "-DincludeScope=runtime", "-DoutputDirectory=" + str(libs)], cwd=work, check=True)
    java = Path(os.environ["JAVA_HOME"]) / "bin"
    module = "verification." + name
    descriptor = work / "module-info.java"
    directives = ["    requires " + m + ";" for m in case["modules"]]
    if case.get("openTo"):
        directives.append("    opens verification to " + ", ".join(case["openTo"]) + ";")
    descriptor.write_text("module " + module + " {\n" + "\n".join(directives) + "\n}\n")
    classes = work / "classes"
    source = HERE / (case["main"] + ".java")
    subprocess.run([java / "javac", "-proc:none", "--module-path", libs, "-d", classes, descriptor, source], check=True)
    jars = sorted(libs.glob("*.jar"))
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
                            "-H:ConfigurationFileDirectories=" + str(trace), "--module-path", modulepath,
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
