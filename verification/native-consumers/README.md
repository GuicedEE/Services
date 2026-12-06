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

Additional modular consumers run with `python3 verify.py CASE --output /tmp/services-native`.

| Case | What it exercises |
| --- | --- |
| `cxf` | A JAX-RS URI template, CXF’s OpenAPI matrix parameter extension through ServiceLoader, a SHA-256 test vector and authorization header removal. |
| `mutiny` | Vert.x worker dispatch, mapped results, failure recovery and runtime shutdown through the Mutiny adapter. |
| `mapping` | MapStruct’s processor generates a real mapper at compile time. The JVM and native executable obtain it through the wrapper and check renamed fields and null handling. |
| `validation` | Hibernate Validator discovers constraints on a record, rejects a blank code and accepts a populated one. The fixture selects Hibernate’s reflection accessor factory for native compatibility. |
| `keycloak` | A realm provider compiles against the Keycloak API. The verifier packages the provider, checks the static JPMS dependency and verifies the JAR contents. Keycloak supplies the host implementation. |

| Additional case | Fixture and observed behavior |
| --- | --- |
| `cluster` | A loopback-only, single-member Hazelcast cluster backs a Vert.x cluster-wide map. The consumer adds and removes the order and verifies cluster shutdown. |
| `ehcache` | JCache discovers Ehcache and verifies a cache hit, bounded expiry and cache destruction. |
| `identity` | `python3 with-identity.py /tmp/services-native` serves the MSAL managed identity endpoint on loopback. Both launchers request a synthetic resource and receive the fixture token. |
| `sqlserver` | With Docker and acceptance of the SQL Server Developer image terms, run `ACCEPT_EULA=Y ./with-sqlserver.sh /tmp/services-native`. The JDBC driver discovers the ephemeral server, inserts and reads a temporary row, and rolls back its table. The fixture removes the container and its volume. |

With Docker, run `./with-orm-cache.sh /tmp/services-native ormcache` for
Hibernate JCache with Ehcache, or use `hazelcastorm` for the Hazelcast Hibernate
region factory. Both consumers connect to a disposable PostgreSQL instance,
enable the reflection accessor and Hibernate's no-op bytecode provider, and
verify a query result, a cache hit, eviction and repopulation. The Hazelcast
consumer also verifies expiry in a region with a three-second TTL and shuts
down its loopback member. The script removes the database container and volume.
