#!/bin/bash
set -euo pipefail
cd "$(dirname "$0")/.."
tmp="$(mktemp -d)"
trap 'rm -rf "$tmp"' EXIT
kotlinc app/src/main/java/ru/mirea/belenkov/module2/Models.kt checks/ModelChecks.kt -include-runtime -d "$tmp/checks.jar"
java -jar "$tmp/checks.jar"
