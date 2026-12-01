#!/bin/bash
# Compila y ejecuta (Linux / Mac)
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name '*.java') && java -cp bin Main
