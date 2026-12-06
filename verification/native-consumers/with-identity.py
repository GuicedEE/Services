"""Verify the MSAL App Service identity exchange against a disposable loopback endpoint."""
import json
import os
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path
import subprocess
import sys
import threading
import time
from urllib.parse import parse_qs, urlsplit

class Endpoint(BaseHTTPRequestHandler):
    def do_GET(self):
        url = urlsplit(self.path)
        if (url.path != "/identity" or self.headers.get("X-IDENTITY-HEADER") != "local-test"
                or parse_qs(url.query).get("resource") != ["https://fixture.invalid"]):
            self.send_error(400)
            return
        data = json.dumps(dict(access_token="local-fixture-token", token_type="Bearer",
                               resource="https://fixture.invalid", expires_on=str(int(time.time()) + 3600))).encode()
        self.send_response(200)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)
        self.server.calls += 1

if __name__ == "__main__":
    output = Path(sys.argv[1]).resolve()
    with ThreadingHTTPServer(("127.0.0.1", 0), Endpoint) as server:
        server.calls = 0
        thread = threading.Thread(target=server.serve_forever)
        thread.start()
        try:
            env = dict(os.environ, IDENTITY_ENDPOINT=f"http://127.0.0.1:{server.server_port}/identity",
                       IDENTITY_HEADER="local-test")
            subprocess.run([sys.executable, Path(__file__).with_name("verify.py"), "identity", "--output", output],
                           env=env, check=True)
            if server.calls != 2:
                raise RuntimeError(f"Expected one local identity exchange per launcher, got {server.calls}")
        finally:
            server.shutdown()
            thread.join()
