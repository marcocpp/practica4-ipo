package tecnicos;

/**
 * Identificadores de todas las cadenas de texto de la interfaz.
 * <p>
 * El ordinal de cada constante es la posición (empezando en 0) de la cadena
 * dentro del bloque de textos de cada idioma en el fichero {@code idiomas.txt}.
 * El comentario de cada constante muestra el texto en español como referencia.
 * Ningún texto visible está escrito en el código: todos se leen del fichero.
 */
public enum Txt {
    /** [0] Español */
    NOMBRE_IDIOMA,
    /** [1] Gestión de Técnicos */
    APP_TITULO,
    /** [2] Archivo */
    MENU_ARCHIVO,
    /** [3] Guardar datos */
    MENU_GUARDAR,
    /** [4] Salir */
    MENU_SALIR,
    /** [5] Técnicos */
    MENU_TECNICOS,
    /** [6] Alta de técnico... */
    MENU_ALTA,
    /** [7] Baja de técnico... */
    MENU_BAJA,
    /** [8] Consulta de técnico... */
    MENU_CONSULTA,
    /** [9] Modificación de técnico... */
    MENU_MODIFICACION,
    /** [10] Listado de técnicos... */
    MENU_LISTADO,
    /** [11] Idioma */
    MENU_IDIOMA,
    /** [12] Recargar fichero de idiomas */
    MENU_RECARGAR,
    /** [13] Ayuda */
    MENU_AYUDA,
    /** [14] Acerca de... */
    MENU_ACERCA,
    /** [15] DNI: */
    CAMPO_DNI,
    /** [16] Nombre: */
    CAMPO_NOMBRE,
    /** [17] Teléfono: */
    CAMPO_TELEFONO,
    /** [18] DNI */
    COL_DNI,
    /** [19] Nombre */
    COL_NOMBRE,
    /** [20] Teléfono */
    COL_TELEFONO,
    /** [21] Aceptar */
    BTN_ACEPTAR,
    /** [22] Cancelar */
    BTN_CANCELAR,
    /** [23] Buscar */
    BTN_BUSCAR,
    /** [24] Eliminar */
    BTN_ELIMINAR,
    /** [25] Guardar cambios */
    BTN_GUARDAR,
    /** [26] Cerrar */
    BTN_CERRAR,
    /** [27] Sí */
    BTN_SI,
    /** [28] No */
    BTN_NO,
    /** [29] Alta de técnico */
    TIT_ALTA,
    /** [30] Baja de técnico */
    TIT_BAJA,
    /** [31] Consulta de técnico */
    TIT_CONSULTA,
    /** [32] Ficha del técnico */
    TIT_FICHA,
    /** [33] Modificación de técnico */
    TIT_MODIFICACION,
    /** [34] Listado de técnicos */
    TIT_LISTADO,
    /** [35] Error */
    TIT_ERROR,
    /** [36] Información */
    TIT_INFO,
    /** [37] Confirmación */
    TIT_CONFIRMAR,
    /** [38] Aviso */
    TIT_AVISO,
    /** [39] Acerca de Gestión de Técnicos */
    TIT_ACERCA,
    /** [40] Introduzca los datos del nuevo técnico. */
    INSTR_ALTA,
    /** [41] Introduzca el DNI del técnico que desea dar de baja. */
    INSTR_BAJA,
    /** [42] Introduzca el DNI del técnico que desea consultar. */
    INSTR_CONSULTA,
    /** [43] Introduzca el DNI del técnico y pulse Buscar. */
    INSTR_MODIFICACION,
    /** [44] Modifique los datos y pulse Guardar cambios. */
    INSTR_MODIFICACION_2,
    /** [45] Filtrar: */
    FILTRO,
    /** [46] Técnicos registrados: {0} */
    ESTADO_REGISTROS,
    /** [47] Idioma: {0} */
    ESTADO_IDIOMA,
    /** [48] Mostrando {0} de {1} técnicos */
    ESTADO_LISTADO,
    /** [49] Se ha dado de alta al técnico {0} (DNI {1}). */
    MSG_ALTA_OK,
    /** [50] Se ha dado de baja al técnico {0} (DNI {1}). */
    MSG_BAJA_OK,
    /** [51] Se han guardado los cambios del técnico con DNI {0}. */
    MSG_MOD_OK,
    /** [52] No ha modificado ningún dato del técnico. */
    MSG_SIN_CAMBIOS,
    /** [53] Se han guardado {0} técnicos en el fichero {1}. */
    MSG_GUARDADO_OK,
    /** [54] ¿Seguro que desea dar de baja al técnico {0} (DNI {1})? / Esta operación no se puede deshacer. */
    MSG_CONFIRMAR_BAJA,
    /** [55] ¿Desea salir de todos modos? Se perderán los cambios realizados. */
    MSG_SALIR_SIN_GUARDAR,
    /** [56] Se han cargado {0} idiomas del fichero {1}. */
    MSG_IDIOMAS_RECARGADOS,
    /** [57] Gestión de Técnicos, versión 1.0 / Práctica 4 de Interacción Persona-Ordenador: Internacionalización. / Aplicación nº 45: técnicos (DNI, nombre y teléfono). / Idiomas disponibles: {0} */
    MSG_ACERCA,
    /** [58] El campo DNI es obligatorio. */
    ERR_DNI_VACIO,
    /** [59] El DNI «{0}» no tiene un formato válido: debe tener 8 dígitos y una letra (por ejemplo, 12345678Z) o, si es un NIE, una letra X, Y o Z, 7 dígitos y una letra. */
    ERR_DNI_FORMATO,
    /** [60] La letra del DNI «{0}» no es correcta: para el número {1} la letra debe ser {2}. */
    ERR_DNI_LETRA,
    /** [61] Ya existe un técnico con el DNI {0}. */
    ERR_DNI_DUPLICADO,
    /** [62] No existe ningún técnico con el DNI {0}. */
    ERR_DNI_NO_EXISTE,
    /** [63] El campo Nombre es obligatorio. */
    ERR_NOMBRE_VACIO,
    /** [64] El nombre «{0}» contiene caracteres no permitidos: sólo se admiten letras, espacios, guiones, apóstrofos y puntos. */
    ERR_NOMBRE_FORMATO,
    /** [65] El nombre no puede tener más de {0} caracteres (tiene {1}). */
    ERR_NOMBRE_LARGO,
    /** [66] El campo Teléfono es obligatorio. */
    ERR_TEL_VACIO,
    /** [67] El teléfono «{0}» no es válido: debe tener 9 dígitos, opcionalmente precedidos de un prefijo internacional (por ejemplo, +34 600123456). */
    ERR_TEL_FORMATO,
    /** [68] No se ha encontrado el fichero de datos {0}. La aplicación empezará sin técnicos y el fichero se creará al salir. */
    ERR_DATOS_NO_EXISTE,
    /** [69] No se ha podido leer el fichero de datos {0}: {1} */
    ERR_DATOS_LEER,
    /** [70] Se han ignorado {0} líneas incorrectas del fichero de datos (no se volverán a guardar): / {1} */
    ERR_DATOS_LINEAS,
    /** [71] Línea {0}: {1} */
    ERR_LINEA,
    /** [72] se esperaban 3 campos separados por tabuladores y hay {0}. */
    ERR_LINEA_CAMPOS,
    /** [73] No se ha podido guardar el fichero de datos {0}: {1} */
    ERR_GUARDAR,
    /** [74] No se encuentra la imagen {0} indicada en el fichero de idiomas. */
    ERR_IMAGEN,
    /** [75] Error en el fichero de idiomas {0}: {1} */
    ERR_IDIOMAS,
    /** [76] el fichero no existe o no se puede leer ({0}). */
    ERR_IDIOMAS_NO_EXISTE,
    /** [77] en la línea {0} se esperaba un número y se ha encontrado «{1}». */
    ERR_IDIOMAS_NUMERO,
    /** [78] en la línea {0}, «{1}» no es un código de idioma de 2 letras. */
    ERR_IDIOMAS_CODIGO,
    /** [79] en la línea {0}, el idioma «{1}» está repetido. */
    ERR_IDIOMAS_DUPLICADO,
    /** [80] el fichero termina antes de lo esperado (línea {0}): faltan cadenas o imágenes del idioma «{1}». */
    ERR_IDIOMAS_FIN,
    /** [81] el fichero no contiene ningún idioma. */
    ERR_IDIOMAS_VACIO,
    /** [82] El idioma «{0}» tiene {1} cadenas de texto, pero la aplicación necesita {2}. Los textos que faltan se mostrarán en {3}. */
    AVISO_CADENAS,
    /** [83] El idioma que estaba usando ya no está en el fichero de idiomas. Se usará {0}. */
    AVISO_IDIOMA_ELIMINADO,
    /** [84] Recargar datos del fichero */
    MENU_RECARGAR_DATOS,
    /** [85] Hay cambios sin guardar que se perderán si recarga el fichero de datos. ¿Desea recargarlo? */
    MSG_CONFIRMAR_RECARGAR_DATOS,
    /** [86] Se han cargado {0} técnicos del fichero {1}. */
    MSG_DATOS_RECARGADOS;
}
