@echo off
rem Compila la aplicacion y genera dist\GestionTecnicos.jar.
rem Solo sustituye el .jar: NO toca idiomas.txt, tecnicos.tsv ni img\ de dist\.
cd /d "%~dp0"
if exist build rmdir /s /q build
mkdir build\classes
if not exist dist mkdir dist
javac --release 8 -Xlint:-options -encoding UTF-8 -d build\classes src\tecnicos\*.java || exit /b 1
echo Main-Class: tecnicos.Main> build\manifest.txt
jar cfm dist\GestionTecnicos.jar build\manifest.txt -C build\classes . || exit /b 1
rmdir /s /q build
echo Generado dist\GestionTecnicos.jar
