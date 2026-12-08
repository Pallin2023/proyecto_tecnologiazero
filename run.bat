@echo off
cd /d "%~dp0"
cd src
javac -encoding UTF-8 tecnologiazero\Main.java tecnologiazero\models\*.java tecnologiazero\services\*.java tecnologiazero\utils\*.java tecnologiazero\structures\*.java
if errorlevel 1 (
    echo Hubo errores al compilar.
    pause
    exit /b
)
cd ..
java -Dfile.encoding=UTF-8 tecnologiazero.Main
pause
