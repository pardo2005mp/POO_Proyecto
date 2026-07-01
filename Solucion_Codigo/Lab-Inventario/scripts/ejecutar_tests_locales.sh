#!/usr/bin/env bash
set -e
cd "$(dirname "$0")/.."
rm -rf build-local
mkdir -p build-local/classes
find src/main/java -name "*.java" > build-local/fuentes.txt
find src/testmanual/java -name "*.java" >> build-local/fuentes.txt
javac -encoding UTF-8 -cp "lib/sqlite-jdbc-3.36.0.3.jar" -d build-local/classes @build-local/fuentes.txt
java -cp "build-local/classes:lib/sqlite-jdbc-3.36.0.3.jar" ec.edu.utpl.labinventario.PruebasUnitarias
