#!/usr/bin/env bash
set -e

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

SOURCE="${1:-}"

if [[ -z "$SOURCE" || ! -f "$SOURCE" ]]; then
    echo "ERROR: File Java tidak ditemukan: $SOURCE"
    exit 1
fi

SOURCE="$(realpath "$SOURCE")"
DIRECTORY="$(dirname "$SOURCE")"
CLASS="$(basename "$SOURCE" .java)"

if ! grep -Eq 'static[[:space:]]+void[[:space:]]+main[[:space:]]*\(' "$SOURCE"; then
    echo "ERROR: $CLASS.java tidak memiliki main()."
    exit 1
fi

mapfile -d '' FILES < <(
    find "$DIRECTORY" -type f -name "*.java" -print0
)

if [[ ${#FILES[@]} -eq 0 ]]; then
    echo "ERROR: Tidak ada file Java."
    exit 1
fi

mkdir -p "$ROOT/bin"
find "$ROOT/bin" -mindepth 1 -maxdepth 1 -exec rm -rf -- {} +

echo "========================================"
echo "KOMPILASI: $CLASS"
echo "SUMBER   : $DIRECTORY"
echo "========================================"

javac -encoding UTF-8 -d "$ROOT/bin" "${FILES[@]}" || exit 1

PACKAGE="$(sed -nE 's/^[[:space:]]*package[[:space:]]+([^;]+);.*/\1/p' "$SOURCE" | head -n 1)"
MAIN="$CLASS"

if [[ -n "$PACKAGE" ]]; then
    MAIN="$PACKAGE.$CLASS"
fi

echo
echo "KOMPILASI BERHASIL"
echo "MENJALANKAN: $MAIN"
echo "----------------------------------------"

exec java -cp "$ROOT/bin" "$MAIN"
