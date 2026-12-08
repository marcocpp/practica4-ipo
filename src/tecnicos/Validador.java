package tecnicos;

import java.util.regex.Pattern;

/** Validación y normalización de los campos de un técnico. */
public final class Validador {

    public static final int MAX_NOMBRE = 60;

    private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";
    private static final Pattern DNI = Pattern.compile("[0-9]{8}[A-Z]");
    private static final Pattern NIE = Pattern.compile("[XYZ][0-9]{7}[A-Z]");
    private static final Pattern NOMBRE = Pattern.compile("\\p{L}[\\p{L} .'’-]*");
    private static final Pattern TELEFONO = Pattern.compile("(\\+[0-9]{1,3})?[0-9]{9}");

    private Validador() {
    }

    /** Valida un DNI o NIE (con su letra de control) y lo devuelve en mayúsculas y sin espacios ni guiones. */
    public static String dni(String texto) throws ErrorApp {
        String s = texto == null ? "" : texto.trim();
        if (s.isEmpty()) {
            throw new ErrorApp(Txt.ERR_DNI_VACIO);
        }
        String n = s.toUpperCase().replaceAll("[\\s.-]", "");
        String numero;
        if (DNI.matcher(n).matches()) {
            numero = n.substring(0, 8);
        } else if (NIE.matcher(n).matches()) {
            numero = "XYZ".indexOf(n.charAt(0)) + n.substring(1, 8);
        } else {
            throw new ErrorApp(Txt.ERR_DNI_FORMATO, s);
        }
        char esperada = LETRAS_DNI.charAt(Integer.parseInt(numero) % 23);
        if (n.charAt(8) != esperada) {
            throw new ErrorApp(Txt.ERR_DNI_LETRA, s, n.substring(0, 8), esperada);
        }
        return n;
    }

    /** Valida un nombre y lo devuelve sin espacios sobrantes. */
    public static String nombre(String texto) throws ErrorApp {
        String s = texto == null ? "" : texto.trim().replaceAll("\\s+", " ");
        if (s.isEmpty()) {
            throw new ErrorApp(Txt.ERR_NOMBRE_VACIO);
        }
        if (!NOMBRE.matcher(s).matches()) {
            throw new ErrorApp(Txt.ERR_NOMBRE_FORMATO, s);
        }
        if (s.length() > MAX_NOMBRE) {
            throw new ErrorApp(Txt.ERR_NOMBRE_LARGO, MAX_NOMBRE, s.length());
        }
        return s;
    }

    /** Valida un teléfono y lo devuelve sin espacios, puntos ni guiones (p. ej. +34600123456). */
    public static String telefono(String texto) throws ErrorApp {
        String s = texto == null ? "" : texto.trim();
        if (s.isEmpty()) {
            throw new ErrorApp(Txt.ERR_TEL_VACIO);
        }
        String n = s.replaceAll("[\\s.()-]", "");
        if (!TELEFONO.matcher(n).matches()) {
            throw new ErrorApp(Txt.ERR_TEL_FORMATO, s);
        }
        return n;
    }
}
