# Gestión de Técnicos — Práctica 4 IPO (Internacionalización)

Aplicación nº 45: **Técnicos** con los campos `dni` (clave primaria), `nombre` y `telefono`.
Java + Swing, sin bibliotecas externas. Idiomas incluidos: **español** e **inglés**.

---

## Índice

1. [Ejecutar y compilar](#1-ejecutar-y-compilar)
2. [Estructura de carpetas](#2-estructura-de-carpetas)
3. [La interfaz: menú de escritorio y ventanas](#3-la-interfaz-menú-de-escritorio-y-ventanas)
4. [Las operaciones: alta, baja, consulta y modificación](#4-las-operaciones-alta-baja-consulta-y-modificación)
5. [Validación de los campos](#5-validación-de-los-campos)
6. [Cómo está hecho por dentro (clases)](#6-cómo-está-hecho-por-dentro-clases)
7. [Persistencia: el fichero TSV](#7-persistencia-el-fichero-tsv)
8. [Internacionalización](#8-internacionalización)
9. [Añadir, quitar y modificar idiomas](#9-añadir-quitar-y-modificar-idiomas)
10. [Modificar los datos a mano](#10-modificar-los-datos-a-mano)
11. [Errores: cómo provocarlos en la corrección](#11-errores-cómo-provocarlos-en-la-corrección)
12. [Preguntas que te pueden hacer en la corrección](#12-preguntas-que-te-pueden-hacer-en-la-corrección)

---

## 1. Ejecutar y compilar

**Ejecutar** (requiere Java 11 o superior):

```sh
cd dist
java -jar GestionTecnicos.jar
```

En Windows también vale con doble clic en `GestionTecnicos.jar`.

El programa busca `idiomas.txt`, `tecnicos.tsv` e `img/` **en la carpeta donde está el `.jar`**, aunque lo lances
desde otra carpeta (`java -jar ruta/dist/GestionTecnicos.jar`).

**Idioma al arrancar**, por este orden:
1. El último idioma elegido (guardado en `dist/config.properties`).
2. El idioma del sistema operativo, si está en el fichero de idiomas.
3. El primero del fichero.

**Compilar** (solo si cambias el código fuente; para cambiar idiomas o datos **no hace falta**):

```sh
./build.sh        # Linux / macOS
build.bat         # Windows
```

Solo regenera `dist/GestionTecnicos.jar`. **No toca** `idiomas.txt`, `tecnicos.tsv` ni `img/`, así que recompilar
nunca deshace tus cambios en idiomas o datos.

---

## 2. Estructura de carpetas

```
practica4/
├── dist/                         ← LA APLICACIÓN (es lo único que hace falta para ejecutarla)
│   ├── GestionTecnicos.jar       ← el programa compilado
│   ├── idiomas.txt               ← textos e imágenes de cada idioma (EDITABLE)
│   ├── tecnicos.tsv              ← datos de los técnicos (EDITABLE)
│   ├── img/                      ← banderas y portadas de cada idioma
│   ├── LEEME.txt                 ← instrucciones + en qué línea está cada texto
│   └── config.properties         ← último idioma usado (se crea solo, se puede borrar)
├── src/tecnicos/*.java           ← código fuente
├── herramientas/GenerarImagenes.java  ← dibuja las banderas y portadas (no es parte de la app)
├── build.sh / build.bat          ← compilación
└── memoria/                      ← memoria en PDF + capturas
```

Cada fichero editable existe **una sola vez**, en `dist/`.

---

## 3. La interfaz: menú de escritorio y ventanas

Hay **una única ventana principal**, que contiene:

- **Barra de menús**:
  - **Archivo**: Guardar datos (Ctrl+S), Recargar datos del fichero (Ctrl+O), Salir (Ctrl+Q).
  - **Técnicos**: Alta (Ctrl+N), Baja (Ctrl+D), Consulta (Ctrl+F), Modificación (Ctrl+E), Listado (Ctrl+L).
  - **Idioma**: un elemento por cada idioma del fichero, con su bandera, y «Recargar fichero de idiomas» (Ctrl+R).
  - **Ayuda**: Acerca de.
- **Cabecera** con el título y la **bandera** del idioma activo.
- **Imagen internacionalizada** (portada «Bienvenido» / «Welcome»).
- **Barra de estado**: número de técnicos registrados e idioma activo.

Reglas que cumplen todas las ventanas (las pide el enunciado):

- **Cada operación abre una ventana nueva** (`JDialog`), que se crea de cero cada vez.
- Es **modal** y su **propietaria es la ventana principal**: aparece centrada encima y no se puede usar la principal
  mientras está abierta.
- **Se cierra sola al completarse la operación**. También se cierra con Cancelar o con la tecla Escape.
- La tecla Intro pulsa el botón principal (Aceptar, Buscar...).
- Todas tienen **título**, **instrucciones**, **campos** y **botones**, todo traducido.
- Los **errores y confirmaciones** salen en **otra ventana emergente encima de la ventana de la operación**.
  Jerarquía: Principal → Operación → Mensaje.
- Tras un error, la ventana de la operación **sigue abierta** para corregir el dato sin volver a escribirlo todo.

---

## 4. Las operaciones: alta, baja, consulta y modificación

| Operación | Qué haces | Qué pasa |
|---|---|---|
| **Alta** (Ctrl+N) | Escribes DNI, nombre y teléfono y pulsas **Aceptar** | Se comprueban los datos. Si todo está bien, se añade, sale «Se ha dado de alta al técnico…» y la ventana se cierra |
| **Baja** (Ctrl+D) | Escribes el DNI y pulsas **Eliminar** | Pregunta «¿Seguro que desea dar de baja al técnico X?» con **Sí/No** (por defecto **No**, para evitar borrados accidentales). Si dices Sí, lo borra, avisa y la ventana se cierra |
| **Consulta** (Ctrl+F) | Escribes el DNI y pulsas **Buscar** | Si existe, esa ventana se cierra y se abre la **Ficha del técnico**, de solo lectura, con botón Cerrar |
| **Modificación** (Ctrl+E) | 1) Escribes el DNI y pulsas **Buscar**; 2) se rellenan sus datos y se activan los campos; 3) los cambias y pulsas **Guardar cambios** | Se comprueban los datos nuevos, se guarda y la ventana se cierra. Se puede cambiar **también el DNI**, siempre que el nuevo no esté ya en uso. Si no cambias nada, avisa de que no hay cambios |
| **Listado** (Ctrl+L) | Nada, solo mirar | Muestra una tabla con todos los técnicos. Se puede **ordenar** pulsando en las columnas y **filtrar** escribiendo en «Filtrar». Abajo indica «Mostrando X de Y técnicos» |

Al cerrar cualquier operación se actualiza el contador «Técnicos registrados: N» de la barra de estado.

---

## 5. Validación de los campos

Está en `Validador.java`. Cada método **comprueba** el dato y lo devuelve **normalizado** (limpio), o lanza un error.

### DNI

- Formato DNI: **8 números + 1 letra** (`12345678Z`).
- Formato NIE: **X, Y o Z + 7 números + 1 letra** (`X1234567L`).
- **Comprueba la letra de control**: se divide el número entre 23 y el resto indica la posición en la tabla
  `TRWAGMYFPDXBNJZSQVHLCKE`. En los NIE, la X vale 0, la Y vale 1 y la Z vale 2.
  - Ejemplo: 12345678 % 23 = 14 → posición 14 → **Z**.
  - Si la letra no coincide, el error dice cuál debería ser.
- Normaliza: pasa a mayúsculas y quita espacios, puntos y guiones (`12345678-z` → `12345678Z`).

### Nombre

- Obligatorio.
- Solo **letras** (incluidas tildes, ñ, ç…), espacios, guiones, apóstrofos y puntos. Así se admite `John O'Connor`
  o `Ana-Belén`, pero **nunca un tabulador**, que estropearía el TSV.
- Máximo **60 caracteres**.
- Normaliza: quita los espacios sobrantes.

### Teléfono

- **9 cifras**, con **prefijo internacional opcional** (`+34`).
- Normaliza: quita espacios, puntos, guiones y paréntesis (`+34 600 12 34 56` → `+34600123456`).

---

## 6. Cómo está hecho por dentro (clases)

```
Ventana (DialogoAlta, DialogoBaja, DialogoConsulta, DialogoModificacion)
     │  texto que escribe el usuario
     ▼
Tecnico.crear(dni, nombre, tel) ──► Validador (comprueba y normaliza)
     │  objeto Tecnico válido
     ▼
GestorTecnicos  ── TreeMap<String, Tecnico> en memoria (clave = DNI)
     │  alta() / baja() / consulta() / modificacion()
     ▼
tecnicos.tsv  (se lee al arrancar, se sobrescribe al salir)
```

| Clase | Qué hace |
|---|---|
| `Main` | Arranque: encuentra la carpeta del `.jar`, carga los idiomas, elige el idioma, carga los datos y abre la ventana principal |
| `Tecnico` | El registro: `dni`, `nombre`, `telefono` |
| `Validador` | Comprueba y normaliza cada campo (sección 5) |
| `GestorTecnicos` | Los datos en memoria (`TreeMap`), las 4 operaciones CRUD y la lectura/escritura del TSV |
| `ErrorApp` | El error de la aplicación: guarda la **clave** del mensaje y sus datos, no el texto |
| `VentanaPrincipal` | La ventana principal con el menú, las imágenes y la barra de estado |
| `DialogoBase` | Base común de todas las ventanas de operación: título, formulario, botones, Escape/Intro, modal |
| `DialogoAlta`, `DialogoBaja`, `DialogoConsulta`, `DialogoFicha`, `DialogoModificacion`, `DialogoListado` | Una ventana por operación |
| `Avisos` | Las ventanas emergentes de error, aviso, información y confirmación Sí/No |
| `Txt` | Enumerado con un nombre para cada texto de la interfaz (sección 8) |
| `Idioma` | Un idioma: código, lista de textos y lista de imágenes |
| `FicheroIdiomas` | Lee `idiomas.txt` |
| `I18n` | El idioma activo y la traducción de textos e imágenes |

### `GestorTecnicos` en detalle

- Guarda los técnicos en un **`TreeMap<String, Tecnico>`** cuya clave es el DNI:
  - buscar por DNI es inmediato;
  - no puede haber dos técnicos con el mismo DNI;
  - el listado sale **ordenado por DNI** sin hacer nada más.
- `alta(t)`: falla con «Ya existe un técnico con el DNI…» si el DNI ya está.
- `consulta(dni)`: primero **valida el DNI** (así, si escribes `1234`, el error es «formato no válido» y no
  «no existe») y luego lo busca. Falla con «No existe ningún técnico…».
- `baja(dni)`: usa `consulta` y lo quita del mapa.
- `modificacion(dniOriginal, nuevo)`: si el DNI cambia y el nuevo ya lo tiene otro técnico, falla. Si no, quita el
  antiguo y mete el nuevo.
- Cada cambio activa la marca **`modificado`** («hay cambios sin guardar»), que se desactiva al guardar o al cargar.

### Cómo viaja un error

1. El usuario escribe `12345678A` y pulsa Aceptar.
2. `Validador.dni()` lanza `new ErrorApp(Txt.ERR_DNI_LETRA, "12345678A", "12345678", 'Z')`.
3. La ventana lo captura y llama a `Avisos.error(this, e)`.
4. Solo **en ese momento** se busca el texto de `ERR_DNI_LETRA` en el idioma activo y se rellenan `{0}`, `{1}` y `{2}`:
   > La letra del DNI «12345678A» no es correcta: para el número 12345678 la letra debe ser Z.

Por eso **el mismo error sale en español o en inglés** según el idioma activo.

---

## 7. Persistencia: el fichero TSV

`dist/tecnicos.tsv` es texto en UTF-8. La primera línea es una cabecera opcional y después hay un técnico por línea,
con los tres campos separados por **tabuladores** (TSV = *Tab Separated Values*):

```
dni→nombre→telefono
12345678Z→Lucía Fernández Ruiz→600123456
```

(→ = tabulador)

- **Al arrancar** se lee entero y se carga en memoria.
  - Si no existe, avisa y empieza vacío; el fichero se crea al salir.
  - Las líneas incorrectas (campos que faltan, DNI inválido, DNI repetido…) **se descartan** y se avisa de cada una
    con su **número de línea** y el motivo.
- **Al salir** (Archivo › Salir o cerrando la ventana) **se sobrescribe** con lo que hay en memoria.
  - Se escribe primero en un fichero temporal que luego sustituye al original, para no perder datos si falla a mitad.
  - Si no se puede guardar, avisa y pregunta si quieres salir igualmente.
- **Archivo › Guardar datos** (Ctrl+S): guarda en cualquier momento.
- **Archivo › Recargar datos del fichero** (Ctrl+O): vuelve a leer el TSV (por si lo has editado a mano con la app
  abierta). Si tenías cambios sin guardar, primero pregunta.

---

## 8. Internacionalización

**Idea principal:** en el código **no hay ni un texto visible escrito**. Todo (menús, títulos, etiquetas, botones,
mensajes y errores) se lee de `dist/idiomas.txt`, que está **fuera del `.jar`**. Por eso se pueden añadir, quitar o
cambiar idiomas **sin recompilar**.

### 8.1. El fichero `idiomas.txt`

Sigue exactamente el formato del enunciado:

```
2                        ← número de idiomas
es                       ← código del idioma (2 letras)
87                       ← número de textos
Español                  ← texto 0: nombre del idioma (es lo que sale en el menú Idioma)
Gestión de Técnicos      ← texto 1: título
Archivo                  ← texto 2: menú Archivo
...                      (87 textos en total)
2                        ← número de imágenes
./img/bandera_es.png     ← imagen 0: bandera
./img/portada_es.png     ← imagen 1: imagen internacionalizada
en                       ← siguiente idioma
87
English
...
```

Dos convenciones propias dentro de los textos:

- **`{0}`, `{1}`, `{2}`…** son huecos que se rellenan con datos (DNI, nombre, número de línea…). Cada idioma los pone
  donde le encaje en la frase:
  - `Se ha dado de alta al técnico {0} (DNI {1}).`
  - `Technician {0} (ID {1}) has been added.`
- **`\n`** es un salto de línea dentro de un mensaje.

### 8.2. El enumerado `Txt`: cómo sabe el código qué línea es cada texto

El formato del enunciado identifica los textos **solo por su posición**. Para no usar números sueltos en el código,
cada texto tiene un nombre en el enumerado `Txt`, y **su ordinal (posición en el enum) es su posición en el fichero**:

```java
public enum Txt {
    NOMBRE_IDIOMA,   // 0 → "Español" / "English"
    APP_TITULO,      // 1 → "Gestión de Técnicos" / "Technician Management"
    MENU_ARCHIVO,    // 2 → "Archivo" / "File"
    ...
    BTN_ACEPTAR,     // 21 → "Aceptar" / "OK"
    ...
}
```

En el código se escribe `I18n.t(Txt.BTN_ACEPTAR)` y devuelve «Aceptar» o «OK».

Los nombres siguen grupos: `MENU_*` (menús), `CAMPO_*` (etiquetas), `COL_*` (columnas de la tabla), `BTN_*` (botones),
`TIT_*` (títulos de ventanas), `INSTR_*` (instrucciones), `ESTADO_*` (barra de estado), `MSG_*` (mensajes),
`ERR_*` (errores) y `AVISO_*` (avisos).

### 8.3. La clase `I18n`: la traducción

`I18n.t(clave, datos...)`:

1. Coge el texto de la posición `clave.ordinal()` del **idioma activo**.
2. Si ese idioma no lo tiene (traducción incompleta), lo coge del **idioma de respaldo** (el primero del fichero).
3. Cambia `\n` por un salto de línea.
4. Sustituye `{0}`, `{1}`… por los datos.

**¿Por qué no se usa `MessageFormat` de Java?** Porque trata el apóstrofo `'` como carácter especial, y frases como
*"You have not changed any of the technician's details"* saldrían mal. Con la sustitución propia, quien traduce no
tiene que conocer esa regla.

### 8.4. Títulos y botones de las ventanas emergentes

Los métodos normales de `JOptionPane` ponen botones con los textos de Swing («OK», «Yes», «No»), que dependen de Java
y no del fichero. Por eso `Avisos` usa siempre **`showOptionDialog` pasándole los botones ya traducidos**:

```java
String si = I18n.t(Txt.BTN_SI), no = I18n.t(Txt.BTN_NO);
JOptionPane.showOptionDialog(padre, mensaje, I18n.t(Txt.TIT_CONFIRMAR),
        YES_NO_OPTION, QUESTION_MESSAGE, null, new Object[]{si, no}, no);
```

Así **título, mensaje y botones** salen todos de `idiomas.txt`. Las ventanas de operación reciben también el título
traducido (en `DialogoBase`) y sus botones se crean con `boton(Txt.BTN_…)`.

### 8.5. Imágenes internacionalizadas

Cada idioma declara 2 imágenes:

- **Imagen 0 = bandera.** Sale arriba a la derecha, en la barra de estado, en el menú Idioma y en «Acerca de».
- **Imagen 1 = portada.** Su contenido cambia según el idioma: «Bienvenido / Gestión de Técnicos» frente a
  «Welcome / Technician Management».

Las rutas son relativas a la carpeta del `.jar`. Si falta una imagen, sale un error con su ruta y la aplicación
sigue funcionando.

### 8.6. Cambiar de idioma sin reiniciar

- El menú **Idioma se construye a partir del fichero**: un elemento por cada idioma leído, con su nombre (texto 0) y
  su bandera. Por eso un idioma nuevo aparece solo y uno borrado desaparece solo.
- Al elegir un idioma, `VentanaPrincipal.aplicarIdioma()` **reconstruye la barra de menús** y vuelve a poner todos los
  textos e imágenes.
- Las ventanas de operación leen los textos al crearse y se crea una nueva cada vez, así que siempre salen en el
  idioma activo.
- El idioma elegido se guarda en `config.properties`.

### 8.7. Robustez del lector de idiomas (`FicheroIdiomas`)

- Lee idiomas **hasta el final del fichero**: si olvidas cambiar el número de idiomas de la primera línea, funciona
  igual.
- Si el fichero está mal (falta un número, el código no tiene 2 letras, un idioma está repetido o el fichero se
  acaba antes de tiempo), muestra un error **con el número de línea**, y se queda con los idiomas que leyó bien antes
  del error.
- Acepta líneas en blanco entre idiomas, saltos de línea de Windows y la marca BOM del Bloc de notas.
- **Idioma con menos textos de los necesarios:** los que faltan salen en el idioma de respaldo y la aplicación avisa.
  Si tiene de más, los sobrantes se ignoran.
- Si **no se puede cargar ningún idioma**, sale el único mensaje fijo del programa, en español e inglés a la vez (no
  hay de dónde sacar el texto) y el programa se cierra.

---

## 9. Añadir, quitar y modificar idiomas

Todo se hace editando `dist/idiomas.txt` con cualquier editor (guardando en **UTF-8**). Después, en la aplicación,
usa **Idioma › Recargar fichero de idiomas**, o reiníciala. **No hace falta recompilar.**

`dist/LEEME.txt` tiene una tabla con la línea exacta de cada texto, por ejemplo:

```
  Nº  Línea es  Línea en   Clave            Texto en español
   0       4      96   NOMBRE_IDIOMA    Español
   6      10     102   MENU_ALTA        Alta de técnico...
```

### Modificar un texto

Cambia la línea y recarga. Ejemplo: la línea 10, «Alta de técnico...», cámbiala por «Nuevo técnico...».
**No añadas ni borres líneas** dentro del bloque de textos, porque se identifican por su posición.

### Añadir un idioma (ejemplo: francés)

1. Copia **el bloque entero del inglés** (desde la línea `en` hasta `./img/portada_en.png`) y pégalo al final.
2. Cambia `en` por `fr`.
3. Traduce las 87 líneas. La primera es el nombre que saldrá en el menú: `Français`.
4. Pon `bandera_fr.png` y `portada_fr.png` en `dist/img/` y cambia las dos rutas del final del bloque.
5. (Opcional) cambia el `2` de la primera línea por `3`.
6. Idioma › Recargar fichero de idiomas. Aparece «Français» en el menú.

### Quitar un idioma

Borra su bloque entero (desde su código hasta su última imagen) y recarga. Desaparece del menú. Si era el idioma
activo, se pasa al primero del fichero y se avisa.

> El **primer idioma del fichero es el de respaldo**: conviene que esté completo.

---

## 10. Modificar los datos a mano

`dist/tecnicos.tsv` se puede editar con un editor de texto o con Excel / LibreOffice Calc (guardando como «texto
delimitado por tabulaciones», UTF-8). Una línea por técnico: `dni<TAB>nombre<TAB>telefono`.

⚠️ **Al salir, el programa sobrescribe el fichero con lo que tiene en memoria.** Así que:

- edítalo con el programa **cerrado**, **o**
- si lo tienes abierto, usa **Archivo › Recargar datos del fichero** justo después de editarlo.

---

## 11. Errores: cómo provocarlos en la corrección

| Cómo provocarlo | Mensaje |
|---|---|
| Alta con el DNI vacío | El campo DNI es obligatorio. |
| Alta con DNI `1234` | El DNI «1234» no tiene un formato válido… |
| Alta con DNI `12345678A` | La letra del DNI «12345678A» no es correcta: … la letra debe ser Z. |
| Alta con DNI `12345678Z` (ya existe) | Ya existe un técnico con el DNI 12345678Z. |
| Alta con nombre `Ana 2` | El nombre «Ana 2» contiene caracteres no permitidos… |
| Alta con teléfono `12ab` | El teléfono «12ab» no es válido… |
| Baja, consulta o modificación de `00000000T` | No existe ningún técnico con el DNI 00000000T. |
| Modificación sin cambiar nada | No ha modificado ningún dato del técnico. (aviso) |
| Modificación poniendo el DNI de otro técnico | Ya existe un técnico con el DNI … |
| Borrar `dist/img/portada_en.png` y cambiar a English | The image …/portada_en.png … cannot be found. |
| Poner `x` en lugar del número de textos de un idioma | Error en el fichero de idiomas…: en la línea N se esperaba un número… |
| Quitar textos al final de un idioma y recargar | El idioma «…» tiene N cadenas de texto, pero la aplicación necesita 87… |
| Añadir una línea con 2 campos a `tecnicos.tsv` | Se han ignorado 1 líneas incorrectas… Línea N: se esperaban 3 campos… |
| Hacer un alta y, sin guardar, Archivo › Recargar datos | Hay cambios sin guardar que se perderán… (Sí/No) |
| Poner `tecnicos.tsv` en solo lectura y salir | No se ha podido guardar el fichero de datos… |

DNIs válidos que **no** existen todavía, para probar altas: `00000000T`, `00000001R`, `11111111H`.

---

## 12. Preguntas que te pueden hacer en la corrección

**¿Por qué funciona sin recompilar?**
Porque los textos e imágenes están en `idiomas.txt` e `img/`, **fuera del `.jar`**, y se leen al arrancar o al pulsar
«Recargar fichero de idiomas». El código solo conoce posiciones (el enum `Txt`), nunca textos.

**¿Cómo sabe el programa qué línea corresponde a cada texto?**
Por la posición: el texto número N del bloque de un idioma corresponde a la constante de `Txt` cuyo ordinal es N.

**¿Qué pasa si añado un idioma con menos textos?**
Los que faltan se muestran en el primer idioma del fichero (respaldo) y sale un aviso.

**¿Y si borro el idioma que estoy usando?**
Al recargar, la aplicación pasa al primer idioma del fichero y avisa.

**¿Por qué los botones de los mensajes también se traducen?**
Porque no se usan los botones por defecto de `JOptionPane`, sino `showOptionDialog` con botones cuyo texto sale del
fichero.

**¿Cómo están traducidos los errores?**
El error (`ErrorApp`) guarda la clave del mensaje y sus datos, no el texto. El texto se busca en el idioma activo justo
al mostrarlo.

**¿Dónde se guardan los datos durante la ejecución?**
En memoria, en un `TreeMap<String, Tecnico>` con el DNI como clave. Al arrancar se leen del TSV y al salir se
escriben en él.

**¿Por qué un `TreeMap` y no una lista?**
Buscar por DNI es directo, impide DNIs repetidos y mantiene los técnicos ordenados por DNI para el listado.

**¿Cómo se cumple lo de «ventana nueva por operación que se cierra al acabar»?**
Cada opción del menú hace `new DialogoXxx(...)`. Es un `JDialog` modal hijo de la ventana principal que llama a
`dispose()` cuando la operación termina bien.

**¿Por qué la imagen cuenta como internacionalizada?**
Porque cada idioma indica en `idiomas.txt` su propia imagen de portada, cuyo contenido (el texto dibujado) está en ese
idioma, además de su bandera.
