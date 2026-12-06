#!/bin/zsh
# Compiles the samples. Several people (or agents) can run it at once: a lock makes the builds take turns.
set -e
cd "$(dirname "$0")/.."
LOCK=/tmp/jetpack-compose-advanced-ui.compile.lock
until mkdir "$LOCK" 2>/dev/null; do sleep 3; done
trap 'rmdir "$LOCK"' EXIT
python3 tool/catalog.py gen
./gradlew -q :app:compileDebugKotlin 2>&1 | grep -v "^w:" || true
./gradlew -q :app:compileDebugKotlin >/dev/null 2>&1 && echo "✓ compiles" || { echo "✗ does not compile"; exit 1; }
