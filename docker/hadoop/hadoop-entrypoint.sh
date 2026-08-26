#!/usr/bin/env bash
set -euo pipefail

if [[ -d /data ]]; then
  chown -R hadoop:users /data
fi

exec /usr/local/bin/dumb-init -- \
  setpriv --reuid=hadoop --regid=users --init-groups \
  /opt/starter.sh "$@"
