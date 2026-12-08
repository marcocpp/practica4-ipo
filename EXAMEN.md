# Simulacro de corrección — Práctica 4 (Gestión de Técnicos)

La corrección es **presencial**: el profesor prueba la aplicación delante de ti y te hace preguntas. Este simulacro
reproduce lo que dice el enunciado que se va a evaluar:

| Rúbrica | Peso |
|---|---|
| Funciona la internacionalización **aumentando** idiomas | 20 % |
| Funciona la internacionalización **disminuyendo** idiomas | 20 % |
| **Títulos** de las ventanas emergentes internacionalizados | 15 % |
| **Botones** de las ventanas emergentes internacionalizados | 15 % |
| Funcionan las **4 operaciones** | 15 % |
| **Menú** integrado estilo «menú de escritorio» | 15 % |
| No tiene las ventanas emergentes pedidas | −10 |
| No funciona sin volver a compilar | −10 |

**Cómo usarlo:** intenta contestar o hacer cada ejercicio **antes** de abrir la solución (pulsa en «Solución»).
Las partes 1 y 2 hazlas **con la aplicación abierta** y `dist/idiomas.txt` abierto en un editor.

> Antes de empezar, haz una copia de seguridad de `dist/idiomas.txt` y `dist/tecnicos.tsv` para dejarlo todo como
> estaba al terminar.

---

## Parte 1 — Pruebas prácticas: operaciones y menú (30 %)

### 1.1. «Enséñame el menú de la aplicación.»

<details><summary>Solución</summary>

Una sola ventana principal con barra de menús:

- **Archivo**: Guardar datos, Recargar datos del fichero, Salir.
- **Técnicos**: Alta, Baja, Consulta, Modificación, Listado.
- **Idioma**: Español, English (cada uno con su bandera) y Recargar fichero de idiomas.
- **Ayuda**: Acerca de.

Puntos que conviene mencionar:

- Todas las operaciones tienen atajo de teclado: Ctrl+N alta, Ctrl+D baja, Ctrl+F consulta, Ctrl+E modificación, Ctrl+L listado.
- La ventana principal no tiene formularios: **cada operación abre su propia ventana**.

</details>

### 1.2. «Da de alta a un técnico con DNI 11111111H, nombre Pepe Pérez y teléfono 600 111 222.»

<details><summary>Solución</summary>

1. Técnicos › Alta de técnico… (se abre la ventana **«Alta de técnico»**).
2. Rellenar los campos y pulsar **Aceptar**.
3. Sale una ventana **«Información»**: «Se ha dado de alta al técnico Pepe Pérez (DNI 11111111H)». Botón **Aceptar**.
4. La ventana de alta **se cierra sola** y el contador de abajo sube a «Técnicos registrados: 14».

El teléfono se guarda **normalizado**, como `600111222`. Compruébalo en el Listado.

</details>

### 1.3. «Ahora vuelve a darlo de alta.»

<details><summary>Solución</summary>

Sale una ventana **«Error»**: «Ya existe un técnico con el DNI 11111111H.»

La ventana de alta **sigue abierta** con los datos escritos, para poder corregirlos. Se cierra con Cancelar o Escape.

</details>

### 1.4. «Busca al técnico 12345678Z.»

<details><summary>Solución</summary>

1. Técnicos › Consulta de técnico… → escribir `12345678Z` (también vale `12345678z` o `12345678-Z`) → **Buscar**.
2. La ventana de consulta **se cierra** y se abre otra, **«Ficha del técnico»**, con los tres campos en solo lectura
   (Lucía Fernández Ruiz, 600123456) y un botón **Cerrar**.

</details>

### 1.5. «Cámbiale el teléfono a Pepe Pérez.»

<details><summary>Solución</summary>

1. Técnicos › Modificación de técnico… → escribir `11111111H` → **Buscar**.
2. Se rellenan DNI, nombre y teléfono y se activan los campos de abajo.
3. Cambiar el teléfono → **Guardar cambios** → «Se han guardado los cambios del técnico con DNI 11111111H» → la ventana se cierra.

Extras que puedes enseñar:

- Si pulsas Guardar cambios **sin cambiar nada**, sale el aviso «No ha modificado ningún dato del técnico».
- También se puede cambiar el **DNI**. Si pones el de otro técnico (por ejemplo `12345678Z`), sale el error «Ya existe un técnico con el DNI 12345678Z».

</details>

### 1.6. «Bórralo.»

<details><summary>Solución</summary>

1. Técnicos › Baja de técnico… → `11111111H` → **Eliminar**.
2. Ventana **«Confirmación»**: «¿Seguro que desea dar de baja al técnico Pepe Pérez (DNI 11111111H)? Esta operación no
   se puede deshacer.» Botones **Sí / No**. **No** es el botón por defecto, para que pulsar Intro sin querer no borre.
3. **Sí** → «Se ha dado de baja…» → la ventana se cierra y el contador baja.

</details>

### 1.7. «Cierra la aplicación y vuelve a abrirla. ¿Siguen ahí los cambios?»

<details><summary>Solución</summary>

Sí. Al salir (Archivo › Salir o la X de la ventana) se **sobrescribe `tecnicos.tsv`** con lo que hay en memoria, y al
arrancar se vuelve a leer. Además el programa abre en el **último idioma elegido**, que se guarda en
`config.properties`.

</details>

### 1.8. «Enséñame todos los técnicos.»

<details><summary>Solución</summary>

Técnicos › Listado de técnicos…:

- tabla con columnas DNI / Nombre / Teléfono (sus cabeceras también están traducidas);
- se ordena pulsando en las columnas;
- se filtra escribiendo en «Filtrar»;
- abajo indica «Mostrando X de Y técnicos».

</details>

---

## Parte 2 — Pruebas prácticas: internacionalización (70 %)

> El profesor **editará `idiomas.txt` delante de ti** (o te pedirá que lo hagas). Tenlo abierto en un editor que
> muestre números de línea. Las líneas exactas de cada texto están en `dist/LEEME.txt`.

### 2.1. «Cambia el idioma a inglés. ¿Qué cambia?»

<details><summary>Solución</summary>

Idioma › English. Cambia **todo al momento, sin reiniciar**:

- el título de la ventana y los menús (File, Technicians, Language, Help);
- la **bandera** (arriba a la derecha y en la barra de estado);
- la **imagen de portada**, que pasa de «Bienvenido / Gestión de Técnicos» a «Welcome / Technician Management»;
- la barra de estado («Registered technicians: 13 / Language: English»).

Abre después cualquier operación: título, etiquetas, botones y mensajes salen en inglés.

</details>

### 2.2. «Provoca un error en inglés y enséñame la ventana de error.»

<details><summary>Solución</summary>

Add technician… → DNI `12345678A` → **OK**. Sale una ventana con título **«Error»** y botón **«OK»**: «The letter of the
ID number "12345678A" is wrong: for the number 12345678 the letter must be Z.»

Para los **botones** de confirmación: Remove technician… → `12345678Z` → Remove. La ventana se titula
**«Confirmation»** y tiene los botones **«Yes» / «No»**.

</details>

### 2.3. «Cambia el texto del botón Cancelar por "Volver", sin recompilar.» ⭐

<details><summary>Solución</summary>

1. En `dist/idiomas.txt`, la **línea 26** es `Cancelar` (en inglés, la línea 118 es `Cancel`). Cámbiala por `Volver`
   y guarda.
2. En la aplicación: Idioma › **Recargar fichero de idiomas** (o cerrar y abrir).
3. Abre Alta de técnico…: el botón dice **Volver**. Lo mismo en Baja, Consulta y Modificación, porque todas usan el
   mismo texto.

Idea clave: **no se ha tocado el `.jar`**.

</details>

### 2.4. «Cambia el título de la ventana de alta.»

<details><summary>Solución</summary>

- **Línea 33**: `Alta de técnico`. Es el **título de la ventana** (TIT_ALTA).
- **Línea 10**: `Alta de técnico...` (con puntos suspensivos). Es la **opción del menú** (MENU_ALTA).

Son textos distintos a propósito. Si el profesor cambia la línea 10 y espera que cambie el título, explícale que el
título es la 33. En inglés son las líneas 125 y 102.

</details>

### 2.5. «Cambia el título de las ventanas de error a "¡Atención!".» ⭐

<details><summary>Solución</summary>

**Línea 39** (`Error`) → `¡Atención!` → guardar → Recargar fichero de idiomas. Cualquier error (por ejemplo, Baja de
`00000000T`) sale ya con el título «¡Atención!».

Funciona porque **todas** las ventanas de error usan el mismo texto (TIT_ERROR), que se lee del fichero.

</details>

### 2.6. «Añade el francés.» ⭐⭐ (20 % de la nota)

<details><summary>Solución</summary>

1. Copia el **bloque del inglés completo**, de la línea 94 (`en`) a la 185 (`./img/portada_en.png`), y pégalo al final.
2. En la copia:
   - `en` → `fr`
   - la primera línea de texto, `English` → `Français` (es el nombre que sale en el menú)
   - traduce algunos textos, por ejemplo `File` → `Fichier`
   - las dos últimas líneas: `./img/bandera_fr.png` y `./img/portada_fr.png`
3. Copia dos imágenes a `dist/img/` con esos nombres. En un examen, vale copiar las del inglés y renombrarlas.
4. (Opcional) cambia el `2` de la línea 1 por `3`. **Si se te olvida, funciona igual.**
5. Idioma › Recargar fichero de idiomas → sale «Se han cargado 3 idiomas…» → aparece **Français** en el menú, con su
   bandera. Selecciónalo.

Si no da tiempo a traducirlo todo, lo que no hayas traducido sale con el texto del bloque que copiaste (inglés). La
aplicación no se rompe.

</details>

### 2.7. «Añade el italiano, pero solo con 3 textos traducidos.» ⭐

<details><summary>Solución</summary>

Al final del fichero:

```
it
3
Italiano
Gestione dei tecnici
File
2
./img/bandera_it.png
./img/portada_it.png
```

Ojo: el número de debajo de `it` debe ser **3**, igual que el número de textos que pones.

Al elegir Italiano:

- sale un **aviso**: «El idioma «Italiano» tiene 3 cadenas de texto, pero la aplicación necesita 87. Los textos que
  faltan se mostrarán en Español»;
- el título y el menú «File» salen en italiano y **el resto en español**, que es el idioma de respaldo, porque es el
  primero del fichero.

</details>

### 2.8. «Quita el inglés.» ⭐⭐ (20 % de la nota)

<details><summary>Solución</summary>

1. Borra el bloque del inglés completo, de `en` hasta `./img/portada_en.png`, inclusive.
2. (Opcional) pon `1` en la primera línea.
3. Recargar fichero de idiomas → el menú Idioma solo muestra **Español**.

Si **estabas en inglés** al recargar, sale el aviso «El idioma que estaba usando ya no está en el fichero de idiomas.
Se usará Español» y toda la interfaz pasa a español.

Si en vez de recargar cierras y abres, arranca directamente en español aunque `config.properties` diga `en`, porque
ese idioma ya no existe.

</details>

### 2.9. «¿Y si quito el español y dejo solo el inglés?»

<details><summary>Solución</summary>

También funciona: el inglés pasa a ser el primer idioma y, por tanto, el idioma de **respaldo**. Hay que borrar desde
la línea 2 (`es`) hasta la 93 (`./img/portada_es.png`) y dejar la línea 1 con el número.

</details>

### 2.10. «Cambia la imagen de la portada en español por otra.»

<details><summary>Solución</summary>

Dos maneras, ninguna requiere recompilar:

- sustituir el fichero `dist/img/portada_es.png` por otro con el mismo nombre, **o**
- poner otra ruta en la **línea 93** de `idiomas.txt`.

Después, Recargar fichero de idiomas. Si la ruta no existe, sale el error «No se encuentra la imagen … indicada en el
fichero de idiomas» y la aplicación sigue funcionando sin esa imagen.

</details>

---

## Parte 3 — Preguntas orales sobre el diseño

### 3.1. «¿Cómo has hecho la internacionalización?» (resúmelo en 30 segundos)

<details><summary>Solución</summary>

- **Ningún texto está escrito en el código.** Todos están en `idiomas.txt`, fuera del `.jar`, con el formato del
  enunciado.
- En el código, cada texto tiene un nombre en el enumerado **`Txt`** y su **posición** en el enum es su posición en el
  fichero.
- La clase **`I18n`** guarda el idioma activo, y `I18n.t(Txt.X, datos…)` devuelve el texto con los datos ya puestos.
- Cada idioma trae **dos imágenes**: bandera y portada.
- El menú Idioma se **genera desde el fichero**, y al cambiar de idioma se vuelven a poner todos los textos sin
  reiniciar.

</details>

### 3.2. «¿Por qué no hace falta recompilar para añadir un idioma?»

<details><summary>Solución</summary>

- Porque el programa **no sabe cuántos idiomas hay ni cuáles son**: lee todos los bloques que haya en `idiomas.txt`
  al arrancar o al recargar.
- El código solo conoce **posiciones** de textos, que son iguales en todos los idiomas.
- Los ficheros se buscan **junto al `.jar`**, así que se editan sin tocarlo.

</details>

### 3.3. «¿Cómo sabe el programa que la línea 26 es el botón Cancelar?»

<details><summary>Solución</summary>

- El bloque de textos del español empieza en la línea 4.
- `BTN_CANCELAR` es la constante número 22 del enum `Txt`, así que su texto es el número 22 del bloque:
  4 + 22 = **línea 26**.
- En el código se escribe `I18n.t(Txt.BTN_CANCELAR)`, que hace `idiomaActivo.cadena(Txt.BTN_CANCELAR.ordinal())`.

</details>

### 3.4. «Los botones de JOptionPane salen en inglés por defecto. ¿Cómo los has traducido?»

<details><summary>Solución</summary>

- No uso `showMessageDialog` ni `showConfirmDialog`, que ponen los botones de Swing.
- Uso **`showOptionDialog`**, al que se le pasa un array con los textos de los botones: `new Object[]{ I18n.t(Txt.BTN_SI), I18n.t(Txt.BTN_NO) }`.
- El título también lo paso traducido.
- Todo está centralizado en la clase `Avisos`.

</details>

### 3.5. «¿Cómo se traducen los mensajes de error?»

<details><summary>Solución</summary>

- El error es una excepción propia, **`ErrorApp`**, que guarda la **clave** del mensaje (por ejemplo `ERR_DNI_DUPLICADO`)
  y los **datos** (el DNI), pero **no el texto**.
- El texto se busca en el idioma activo **en el momento de mostrarlo** (`getLocalizedMessage()`).
- Los datos se insertan en los huecos `{0}`, `{1}`…, que cada idioma puede colocar donde quiera dentro de la frase.

</details>

### 3.6. «¿Por qué no usaste `ResourceBundle` / `.properties`, que es lo estándar en Java?»

<details><summary>Solución</summary>

- Porque el enunciado **impone un formato concreto** de fichero de idiomas: número de idiomas, código, número de
  cadenas, cadenas, número de imágenes y rutas.
- `ResourceBundle` usa ficheros clave=valor, uno por idioma, normalmente dentro del `.jar`.
- He mantenido la idea de `ResourceBundle` (claves con nombre en el código, gracias al enum `Txt`) adaptada al
  formato pedido.

</details>

### 3.7. «¿Por qué no usaste `MessageFormat` para los `{0}`?»

<details><summary>Solución</summary>

- Porque `MessageFormat` trata el **apóstrofo** como carácter especial: en *"technician's details"* desaparecería el
  apóstrofo y el `{0}` siguiente no se sustituiría.
- Quien traduce no tendría que saber que hay que escribir `''`.
- Con una sustitución propia (`replace("{0}", …)`) ese problema no existe.

</details>

### 3.8. «¿Qué es la imagen internacionalizada?»

<details><summary>Solución</summary>

- Es la **portada** de la ventana principal (imagen número 1 de cada idioma).
- Su **contenido** está en el idioma: «Bienvenido – Gestión de Técnicos» o «Welcome – Technician Management».
- Además está la **bandera** (imagen número 0), que cambia con el idioma activo.
- Las dos rutas las indica cada idioma en `idiomas.txt`.

</details>

### 3.9. «¿Cómo cumples lo de una ventana nueva por operación que se cierra al acabar?»

<details><summary>Solución</summary>

- Cada opción del menú hace `new DialogoAlta(this, gestor)` (o el diálogo que toque), así que se crea una ventana
  **nueva** cada vez.
- Es un **`JDialog` modal** cuyo **dueño es la ventana principal**.
- Al terminar bien la operación llama a **`dispose()`**.
- Los errores salen en un `JOptionPane` **hijo de esa ventana**, así que la jerarquía es principal → operación → mensaje.

</details>

### 3.10. «¿Dónde están los datos mientras el programa funciona?»

<details><summary>Solución</summary>

- En memoria RAM, en un **`TreeMap<String, Tecnico>`** con el DNI como clave.
- Ventajas: busca directamente por DNI, impide DNIs repetidos y mantiene el listado ordenado.
- Al arrancar se carga desde `tecnicos.tsv` y al salir se sobrescribe.

</details>

### 3.11. «¿Cómo validas el DNI?»

<details><summary>Solución</summary>

- Formato: 8 cifras y una letra, o un NIE (X/Y/Z, 7 cifras y una letra).
- La **letra** es `"TRWAGMYFPDXBNJZSQVHLCKE".charAt(número % 23)`. Ejemplo: 12345678 % 23 = 14 → **Z**.
- En el NIE, la X, la Y y la Z se sustituyen por 0, 1 y 2 para hacer la cuenta.

</details>

### 3.12. «¿Cómo elige el idioma al arrancar?»

<details><summary>Solución</summary>

1. El guardado en `config.properties` (el último que se eligió).
2. Si no hay ninguno, el del sistema operativo, si está en el fichero.
3. Si tampoco, el primero del fichero.

</details>

---

## Parte 4 — Preguntas trampa (casos límite)

> Las respuestas de esta parte están **comprobadas** ejecutando el programa.

### 4.1. «Añado un idioma pero no cambio el número de la primera línea. ¿Funciona?»

<details><summary>Solución</summary>

**Sí.** El lector lee bloques **hasta el final del fichero** y no se fía de ese número. Solo escribe un aviso en la
consola. Lo mismo ocurre al quitar un idioma sin bajar el número.

</details>

### 4.2. «Borro una línea de texto en medio del bloque del inglés. ¿Qué pasa?»

<details><summary>Solución</summary>

- El bloque dice que tiene 87 textos, pero solo quedan 86. El lector toma como texto número 87 la línea siguiente
  (el `2` de las imágenes) y después intenta leer como número `./img/bandera_en.png`.
- Resultado: **ventana de error** «Error en el fichero de idiomas …: en la línea 183 se esperaba un número y se ha
  encontrado «./img/bandera_en.png»».
- El **español, que se leyó bien antes, se conserva**: la aplicación funciona en español.

Lección: los textos se identifican **por posición**, así que **no se pueden añadir ni borrar líneas** dentro de un
bloque, solo cambiar su contenido. Si quieres un idioma con menos textos, quítalos **del final** y **baja el número**.

</details>

### 4.3. «¿Y si la línea que borro es del español, el primer idioma?»

<details><summary>Solución</summary>

El error está en el primer bloque, así que **no se puede leer ningún idioma**. El resultado depende del momento:

- **Si recargas con la aplicación abierta:** sale el error con el número de línea (91) y la aplicación **sigue
  funcionando con los idiomas que tenía cargados**. Corriges el fichero, recargas y listo.
- **Si arrancas el programa así:** no hay ningún idioma del que sacar los textos. Sale un mensaje fijo en español e
  inglés («No se ha podido cargar ningún idioma del fichero / No language could be loaded…»), con la clave del error y
  la línea, y el programa se cierra. Es **el único texto escrito en el código**, y es inevitable: sin idiomas no hay
  textos.

</details>

### 4.4. «Escribo el código del idioma en mayúsculas: `EN`.»

<details><summary>Solución</summary>

Funciona: el código se pasa a minúsculas al leerlo.

</details>

### 4.5. «Pongo dos veces el mismo idioma.»

<details><summary>Solución</summary>

Error con línea: «en la línea 94, el idioma «es» está repetido». Los idiomas anteriores al repetido se conservan.

</details>

### 4.6. «Abro `idiomas.txt` con el Bloc de notas de Windows y lo guardo. ¿Se rompen las tildes?»

<details><summary>Solución</summary>

- El fichero se lee en **UTF-8**, y el Bloc de notas actual guarda en UTF-8 por defecto.
- Si lo guarda con BOM (una marca invisible al principio), se ignora.
- Los saltos de línea de Windows también se aceptan.
- Solo habría problemas si se guardara expresamente como «ANSI».

</details>

### 4.7. «Edito `tecnicos.tsv` con la aplicación abierta y luego la cierro. ¿Qué pasa con mis cambios?»

<details><summary>Solución</summary>

**Se pierden**, porque al salir el programa sobrescribe el fichero con lo que tiene en memoria. Para evitarlo:

- usar **Archivo › Recargar datos del fichero** después de editar, **o**
- editar con el programa cerrado.

Si al recargar había cambios sin guardar en la aplicación, primero pregunta: «Hay cambios sin guardar que se
perderán…».

</details>

### 4.8. «Meto en el TSV una línea con un DNI con la letra mal.»

<details><summary>Solución</summary>

- Al cargar, esa línea **se ignora** y sale un error: «Se han ignorado 1 líneas incorrectas del fichero de datos (no se
  volverán a guardar): Línea N: La letra del DNI…».
- El resto de técnicos se cargan normalmente.
- Al salir, esa línea desaparece del fichero, y el mensaje ya lo advierte.

</details>

### 4.9. «¿Puedo cambiar de idioma con una ventana de operación abierta?»

<details><summary>Solución</summary>

No: las ventanas de operación son **modales** y bloquean la ventana principal (y su menú) mientras están abiertas.
Por eso nunca puede quedar una ventana con un idioma mezclado.

</details>

### 4.10. «¿Qué pasa si mato el programa (cerrar la terminal, apagar) en vez de salir?»

<details><summary>Solución</summary>

Se pierden los cambios desde el último guardado, porque **se guarda al salir**, como pide el enunciado. Para no
perderlos, existe **Archivo › Guardar datos** (Ctrl+S). La escritura usa un fichero temporal, así que el TSV nunca
queda a medio escribir.

</details>

### 4.11. «Borro la bandera del inglés y cambio a inglés.»

<details><summary>Solución</summary>

- Sale **una** ventana de error: «The image …/img/bandera_en.png listed in the language file cannot be found.»
- La aplicación sigue funcionando, simplemente sin bandera.
- En el menú Idioma, el inglés aparece sin icono.

</details>

### 4.12. «Cambio el número de textos del español a 80 pero no borro ninguno.»

<details><summary>Solución</summary>

- El lector lee 80 textos y después intenta leer el texto número 81 como «número de imágenes».
- Resultado: error «en la línea 84 se esperaba un número y se ha encontrado …».
- **El número y las líneas tienen que cuadrar.**

</details>

---

## Parte 5 — «Enséñame en el código…»

Puede que el profesor no mire el código (el enunciado dice que se evalúa la interfaz), pero conviene saber dónde
está cada cosa.

| Te pide… | Dónde está |
|---|---|
| Dónde se lee el fichero de idiomas | `FicheroIdiomas.java`, método `parsear()` |
| Dónde se traduce un texto | `I18n.java`, método `t(...)` |
| La lista de todos los textos | `Txt.java` (cada constante lleva un comentario con su número y el texto en español) |
| Dónde se cambia de idioma | `VentanaPrincipal.java`, `cambiarIdioma()` y `aplicarIdioma()` |
| Dónde se crea el menú Idioma a partir del fichero | `VentanaPrincipal.java`, `crearMenu()` (el bucle `for (Idioma i : I18n.getIdiomas())`) |
| Dónde se traducen los botones de los mensajes | `Avisos.java`, `mostrar()` y `confirmar()` |
| Dónde se cargan las imágenes del idioma | `I18n.java`, `imagen(...)` |
| Dónde se busca la carpeta del `.jar` | `Main.java`, `localizarDirBase()` |
| Las 4 operaciones | `GestorTecnicos.java`: `alta`, `baja`, `consulta`, `modificacion` |
| Leer y guardar el TSV | `GestorTecnicos.java`: `cargar()`, `guardar()` |
| La letra del DNI | `Validador.java`, `dni(...)` |

---

## Checklist del día de la corrección

- [ ] Llevo el `.jar` **junto a** `idiomas.txt`, `tecnicos.tsv` e `img/` (la carpeta `dist/` completa).
- [ ] He comprobado que arranca en el ordenador del laboratorio: `java -version` debe ser 11 o superior.
- [ ] Tengo `dist/LEEME.txt` a mano para encontrar las líneas.
- [ ] Sé añadir el francés en menos de 2 minutos (ejercicio 2.6).
- [ ] Sé quitar el inglés (ejercicio 2.8).
- [ ] Tengo preparado un DNI válido que no exista: `11111111H` o `00000000T`.
- [ ] Sé provocar 3 errores distintos: DNI `12345678A`, DNI `1234` y Baja de `00000000T`.
- [ ] Sé explicar en 30 segundos cómo funciona la internacionalización (pregunta 3.1).
- [ ] Antes de la corrección, `config.properties` está borrado o tiene `idioma=es`, para que arranque en español.
