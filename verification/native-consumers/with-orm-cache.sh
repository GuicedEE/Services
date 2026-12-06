#!/usr/bin/env bash
set -euo pipefail
consumer=$(cd "$(dirname "$0")" && pwd)
output=$(realpath -m "${1:?Pass the evidence directory}")
case "${2:-ormcache}" in
    ormcache|hazelcastorm) consumer_case=${2:-ormcache} ;;
    *) echo 'Expected ormcache or hazelcastorm' >&2; exit 2 ;;
esac
export POSTGRES_PASSWORD=$(openssl rand -hex 20)
image=postgres@sha256:97fb53376be3e4fb1a8a61421daa69dcc3bf2fa39bda3259f5245f9a455af1a9
container=$(docker run -d -p 127.0.0.1::5432 --env POSTGRES_PASSWORD "$image")
trap 'docker rm -fv "$container" >/dev/null' EXIT
endpoint=$(docker port "$container" 5432/tcp)
for ((i=0; i<60; i++)); do
    if docker exec "$container" pg_isready -h 127.0.0.1 -U postgres >/dev/null 2>&1 &&
            (echo >"/dev/tcp/127.0.0.1/${endpoint##*:}") 2>/dev/null; then
        export WRAPPER_POSTGRES_USER=postgres WRAPPER_POSTGRES_PASSWORD="$POSTGRES_PASSWORD"
        export WRAPPER_POSTGRES_URL="jdbc:postgresql://$endpoint/postgres"
        python3 "$consumer/verify.py" "$consumer_case" --output "$output"
        exit 0
    fi
    sleep 1
done
exit 1
