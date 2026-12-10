from pathlib import Path
import subprocess
import re
import sys

ROOT = Path(__file__).resolve().parent.parent
search_dirs = [ROOT / "Praktikum", ROOT / "Project Akhir"]

main_files = []
for folder in search_dirs:
    if folder.exists():
        for file in folder.rglob("*.java"):
            source = file.read_text(encoding="utf-8", errors="replace")
            if re.search(r"\bstatic\s+void\s+main\s*\(", source):
                main_files.append(file)

directories = sorted(set(f.parent for f in main_files))
success = 0
failed = 0

print(f"\nDitemukan {len(main_files)} program Java.\n")

for directory in directories:
    sources = sorted(directory.rglob("*.java"))
    relative = directory.relative_to(ROOT)
    output = ROOT / "bin" / relative
    output.mkdir(parents=True, exist_ok=True)

    print(f"Kompilasi: {relative}")

    result = subprocess.run(
        ["javac", "-encoding", "UTF-8", "-d", str(output)]
        + [str(f) for f in sources],
        cwd=ROOT
    )

    if result.returncode == 0:
        success += 1
        print("  BERHASIL\n")
    else:
        failed += 1
        print("  GAGAL\n")

print("=" * 45)
print(f"Folder program berhasil dikompilasi: {success}")
print(f"Folder program gagal dikompilasi   : {failed}")
print(f"Total program dengan main()        : {len(main_files)}")
print("Lokasi hasil kompilasi              : bin/")
print("=" * 45)

sys.exit(1 if failed else 0)
