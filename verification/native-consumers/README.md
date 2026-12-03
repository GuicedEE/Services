# Linux native wrapper consumers

Build the service wrappers in `cases.json` from the candidate checkout and install them in the Maven repository used by the consumer. Use Maven 4, Python 3.11 or later and GraalVM Community JDK 25 on Linux x86-64. Set `JAVA_HOME` and add its `bin` directory to `PATH`. The disposable PostgreSQL fixture also uses curl, openssl, unzip, tar and xz.

```bash
cd verification/native-consumers
python3 verify.py commons --output /tmp/wrapper-evidence
python3 verify.py jakarta --output /tmp/wrapper-evidence
python3 verify.py jna --output /tmp/wrapper-evidence
bash with-postgres.sh /tmp/wrapper-evidence
```

Each command resolves the runtime dependencies, compiles a named JPMS consumer, runs it with the GraalVM tracing agent, builds the executable and launches it. Each receipt contains the resolved JAR hashes, entry point, native executable hash and assertion markers. The built executable is next to its receipt.

The Commons consumer converts a bean value, updates a counted bag, parses a quoted CSV field, round-trips a multipart item and calculates a mean. The Jakarta consumer checks allowed and denied JACC path and HTTP method combinations. The JNA bridge resolves the platform module and loads the embedded Linux x86-64 dispatch library. It compares libc's process ID with Java's and closes the library.

The PostgreSQL fixture downloads a pinned server archive, initializes a new loopback-only cluster with a generated password and shuts down the server on exit. The JDBC consumer discovers the driver, inserts and reads a row, rolls back and verifies that the temporary table disappeared.

On Linux x86-64, the `serial` case calls the RXTX JNI version function from the
packaged nrjavaserial library. It exercises library loading without opening a
device. Override `os.arch` to check the unsupported-platform diagnostic:

```sh
python3 verify.py serial --output /tmp/services-native
/tmp/services-native/serial-*/serial -Dos.arch=unsupported
```
