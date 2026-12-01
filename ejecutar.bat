@echo off
REM Compila y ejecuta (Windows)
if not exist bin mkdir bin
dir /s /b src\*.java > fuentes.txt
javac -encoding UTF-8 -d bin @fuentes.txt && java -cp bin Main
del fuentes.txt
