#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"

rm -rf bin
mkdir -p bin
javac -d bin model/*.java Interfaces/*.java SwingUI/*.java SwingUI/Buttons/*.java
java -cp bin SwingUI.Menu
