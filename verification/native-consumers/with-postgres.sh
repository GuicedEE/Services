#!/usr/bin/env bash
set -euo pipefail
consumer=$(cd -- "$(dirname -- "$0")" && pwd)
mkdir -p "${1:?Pass an output directory for the runnable consumer and receipt}"
output=$(cd -- "$1" && pwd)
scratch=$(mktemp -d)
cleanup() {
    if [[ -f "$scratch/cluster/postmaster.pid" ]]; then
        "$scratch/bin/pg_ctl" -w -D "$scratch/cluster" -m fast stop || return 1
    fi
    rm -rf -- "$scratch"
}
trap cleanup EXIT
cd "$scratch"
artifact=embedded-postgres-binaries-linux-amd64
version=18.7.0
curl -fsSL "https://repo.maven.apache.org/maven2/io/zonky/test/postgres/$artifact/$version/$artifact-$version.jar" -o bundle.jar
echo '10a1954a80519c634b59a9c452c3a4c5ea24c409fa0a65ba28b76f36157edecc  bundle.jar' | sha256sum -c -
entry=$(unzip -Z1 bundle.jar | grep 'txz$')
unzip -p bundle.jar "$entry" | tar xJf -
export LD_LIBRARY_PATH="$scratch/lib${LD_LIBRARY_PATH:+:$LD_LIBRARY_PATH}"
export WRAPPER_POSTGRES_USER=fixture
WRAPPER_POSTGRES_PASSWORD=$(openssl rand -hex 24)
export WRAPPER_POSTGRES_PASSWORD
umask 077
printf '%s\n' "$WRAPPER_POSTGRES_PASSWORD" > pw
bin/initdb -D cluster -U "$WRAPPER_POSTGRES_USER" --pwfile=pw -A scram-sha-256 --locale=C --encoding=UTF8 > init.log
unlink pw
port=$(python3 -c 'import socket; s=socket.socket(); s.bind(("127.0.0.1",0)); print(s.getsockname()[1]); s.close()')
bin/pg_ctl -w -D cluster -l "$scratch/postgres.log" -o "-h 127.0.0.1 -p $port -k $scratch" start
export WRAPPER_POSTGRES_URL="jdbc:postgresql://127.0.0.1:$port/postgres"
python3 "$consumer/verify.py" postgres --output "$output"
