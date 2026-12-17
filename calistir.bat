@echo off
rem Derler ve calistirir (Windows)
cd /d "%~dp0"
chcp 65001 >nul
if exist out rmdir /s /q out
javac -encoding UTF-8 -d out -sourcepath src src\kargotakip\Uygulama.java
if errorlevel 1 (pause & exit /b 1)
java -Dfile.encoding=UTF-8 -cp out kargotakip.Uygulama
pause
