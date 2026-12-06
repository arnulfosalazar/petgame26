@echo off
cd /d "%~dp0"

if exist bin rmdir /s /q bin
mkdir bin
javac -d bin model\*.java Interfaces\*.java SwingUI\*.java SwingUI\Buttons\*.java
if %errorlevel% neq 0 exit /b %errorlevel%
java -cp bin SwingUI.Menu