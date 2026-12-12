#!/bin/sh
# Compila la aplicación y genera dist/GestionTecnicos.jar.
# Sólo sustituye el .jar: NO toca idiomas.txt, tecnicos.tsv ni img/ de dist/,
# que son los ficheros que se editan para cambiar idiomas y datos.
set -e
cd "$(dirname "$0")"
rm -rf build
mkdir -p build/classes dist
javac --release 8 -Xlint:-options -encoding UTF-8 -d build/classes src/tecnicos/*.java
printf 'Main-Class: tecnicos.Main\n' > build/manifest.txt
jar cfm dist/GestionTecnicos.jar build/manifest.txt -C build/classes .
rm -rf build
echo "Generado dist/GestionTecnicos.jar  ->  cd dist && java -jar GestionTecnicos.jar"
