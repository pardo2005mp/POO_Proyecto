@echo off
cd /d %~dp0\..
if exist build-local rmdir /s /q build-local
mkdir build-local\classes
dir /s /b src\main\java\*.java > build-local\fuentes.txt
dir /s /b src\testmanual\java\*.java >> build-local\fuentes.txt
javac -encoding UTF-8 -cp "lib\sqlite-jdbc-3.36.0.3.jar" -d build-local\classes @build-local\fuentes.txt
java -cp "build-local\classes;lib\sqlite-jdbc-3.36.0.3.jar" ec.edu.utpl.labinventario.PruebasUnitarias
pause
