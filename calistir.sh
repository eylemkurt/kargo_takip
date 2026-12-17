#!/bin/sh
# Derler ve çalıştırır (Linux / macOS)
cd "$(dirname "$0")" || exit 1
rm -rf out
javac -encoding UTF-8 -d out -sourcepath src src/kargotakip/Uygulama.java || exit 1
java -Dfile.encoding=UTF-8 -cp out kargotakip.Uygulama
