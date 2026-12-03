#!/usr/bin/env bash
set -euo pipefail
consumer=$(cd -- "$(dirname -- "$0")" && pwd)
output=$(realpath -m "${1:?Pass a receipt directory}")
: "${ACCEPT_EULA:?Set ACCEPT_EULA=Y to run the SQL Server developer fixture}"
[[ "$ACCEPT_EULA" == Y ]]
export MSSQL_SA_PASSWORD="Aa1!$(openssl rand -hex 20)"
image=mcr.microsoft.com/mssql/server@sha256:4525e3efac9f3e241cb003bb2ff2a82818b502f37e12049d788b1a9fa7e13b7f
container=$(docker run --detach --publish 127.0.0.1::1433 --env ACCEPT_EULA --env MSSQL_SA_PASSWORD --env MSSQL_PID=Developer "$image")
trap 'docker rm -f -v "$container" >/dev/null' EXIT
for ((attempt=0; attempt<90; attempt++)); do
    if docker exec "$container" sh -c 'SQLCMDPASSWORD="$MSSQL_SA_PASSWORD" /opt/mssql-tools18/bin/sqlcmd -S localhost -U sa -C -Q "SELECT 1"' >/dev/null 2>&1; then
        address=$(docker port "$container" 1433/tcp)
        export WRAPPER_SQLSERVER_URL="jdbc:sqlserver://$address;encrypt=true;trustServerCertificate=true;loginTimeout=10"
        python3 "$consumer/verify.py" sqlserver --output "$output"
        exit 0
    fi
    sleep 2
done
echo "SQL Server did not become ready" >&2
exit 1
