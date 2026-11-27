#!/usr/bin/env bash
# Demo requests for the application-record API.
# Usage: demo/demo-requests.sh create [title] | complete | reactivate | read [id]
# Optional: BASE_URL (default http://localhost:8080).

set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
ID_FILE="${TMPDIR:-/tmp}/records-demo-last-id"

# Sends one request, prints the request, the HTTP status line and the JSON body.
# Sets BODY to the response body. Arguments: METHOD PATH [JSON_BODY]
send() {
  local method="$1" path="$2" payload="${3:-}"
  local out
  out="$(mktemp)"
  echo "> $method $path${payload:+  $payload}"
  if [ -n "$payload" ]; then
    curl -sS -o "$out" -w 'HTTP/%{http_version} %{http_code}\n' \
      -X "$method" -H 'Content-Type: application/json' -d "$payload" "$BASE_URL$path"
  else
    curl -sS -o "$out" -w 'HTTP/%{http_version} %{http_code}\n' \
      -X "$method" "$BASE_URL$path"
  fi
  BODY="$(cat "$out")"
  rm -f "$out"
  echo "$BODY"
}

last_id() {
  if [ ! -s "$ID_FILE" ]; then
    echo "No record created yet. Run: $0 create" >&2
    exit 1
  fi
  cat "$ID_FILE"
}

case "${1:-}" in
  create)
    send POST /api/records "{\"title\":\"${2:-Write the demo script}\"}"
    # Remember the id of the new record for the other sub-commands.
    printf '%s' "$BODY" | sed -n 's/.*"id":"\([^"]*\)".*/\1/p' > "$ID_FILE"
    ;;
  complete)
    id="$(last_id)"
    send PUT "/api/records/$id/status" '{"status":"DONE"}'
    ;;
  reactivate)
    id="$(last_id)"
    send PUT "/api/records/$id/status" '{"status":"ACTIVE"}'
    ;;
  read)
    id="${2:-}"
    [ -n "$id" ] || id="$(last_id)"
    send GET "/api/records/$id"
    ;;
  *)
    echo "Usage: $0 create [title] | complete | reactivate | read [id]" >&2
    exit 1
    ;;
esac
