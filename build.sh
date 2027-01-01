#!/usr/bin/env bash
# Rebuilds the patched mod from the original jar.
# Usage: ./build.sh path/to/extra-generators-1.2.1-BETA_1.20.1.jar
# Needs: JDK 17+, Python 3, curl and zip/unzip.
set -euo pipefail
cd "$(dirname "$0")"
[ $# -eq 1 ] || { echo "Usage: $0 <original jar>"; exit 1; }
ORIGINAL="$(cd "$OLDPWD" && realpath "$1")"
OUT="extra-generators-1.2.1-BETA_1.20.1-fix4.jar"
ASM=9.7.1
rm -rf build; mkdir -p build/{tree,stubs,classes,patcher,lib,libs}

CP=""
for module in asm asm-tree asm-analysis asm-util; do
  file="build/lib/$module-$ASM.jar"
  curl -fsSL -o "$file" "https://repo1.maven.org/maven2/org/ow2/asm/$module/$ASM/$module-$ASM.jar"
  CP="$CP:$file"
done

unzip -q "$ORIGINAL" -d build/tree
# the changes are compiled against minimal declarations of Minecraft, JEI and EMI
javac --release 17 -nowarn -d build/stubs $(find tools/stubs -name '*.java')
javac --release 17 -nowarn -cp "build/stubs" -d build/classes $(find src/main/java -name '*.java')
javac -nowarn -cp "$CP" -d build/patcher tools/patcher/*.java
cp -r build/classes/. build/tree/
java -cp "build/patcher$CP:build/stubs" Patch build/tree
java -cp "build/patcher$CP:build/stubs" Patch2 build/tree
python3 tools/patcher/Data.py build/tree
python3 tools/patcher/Data2.py build/tree
cp -r src/main/resources/. build/tree/
(cd build/tree && zip -qrX "../libs/$OUT" .)
echo "Built build/libs/$OUT"
