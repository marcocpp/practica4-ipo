package tecnicos;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Almacén en memoria de los técnicos (un TreeMap indexado por DNI) con las cuatro
 * operaciones básicas y la persistencia en un fichero TSV.
 */
public class GestorTecnicos {

    public static final String CABECERA = "dni\tnombre\ttelefono";

    private final Map<String, Tecnico> tecnicos = new TreeMap<>();
    private final Path fichero;
    private boolean modificado = false;   // hay cambios en memoria sin guardar

    public GestorTecnicos(Path fichero) {
        this.fichero = fichero;
    }

    public Path getFichero() {
        return fichero;
    }

    // ------------------------------------------------------------------ CRUD

    public void alta(Tecnico t) throws ErrorApp {
        if (tecnicos.containsKey(t.getDni())) {
            throw new ErrorApp(Txt.ERR_DNI_DUPLICADO, t.getDni());
        }
        tecnicos.put(t.getDni(), t);
        modificado = true;
    }

    public Tecnico baja(String dni) throws ErrorApp {
        Tecnico t = consulta(dni);
        tecnicos.remove(t.getDni());
        modificado = true;
        return t;
    }

    /** Busca un técnico; el DNI se valida antes, así los errores son más precisos. */
    public Tecnico consulta(String dni) throws ErrorApp {
        String clave = Validador.dni(dni);
        Tecnico t = tecnicos.get(clave);
        if (t == null) {
            throw new ErrorApp(Txt.ERR_DNI_NO_EXISTE, clave);
        }
        return t;
    }

    /** Sustituye el técnico con DNI {@code dniOriginal} por {@code nuevo} (que puede cambiar el DNI). */
    public void modificacion(String dniOriginal, Tecnico nuevo) throws ErrorApp {
        Tecnico viejo = consulta(dniOriginal);
        if (!viejo.getDni().equals(nuevo.getDni()) && tecnicos.containsKey(nuevo.getDni())) {
            throw new ErrorApp(Txt.ERR_DNI_DUPLICADO, nuevo.getDni());
        }
        tecnicos.remove(viejo.getDni());
        tecnicos.put(nuevo.getDni(), nuevo);
        modificado = true;
    }

    public boolean isModificado() {
        return modificado;
    }

    public List<Tecnico> todos() {
        return new ArrayList<>(tecnicos.values());
    }

    public int numero() {
        return tecnicos.size();
    }

    // ----------------------------------------------------------- Persistencia

    /**
     * Carga el fichero TSV. Las líneas incorrectas se ignoran y se devuelven como lista
     * de errores (ya traducidos) para mostrarlos al usuario.
     *
     * @throws ErrorApp si el fichero no existe o no se puede leer
     */
    public List<String> cargar() throws ErrorApp {
        tecnicos.clear();
        modificado = false;
        if (!Files.exists(fichero)) {
            throw new ErrorApp(Txt.ERR_DATOS_NO_EXISTE, fichero);
        }
        List<String> lineas;
        try {
            lineas = Files.readAllLines(fichero, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new ErrorApp(Txt.ERR_DATOS_LEER, fichero, e.getMessage());
        }
        List<String> errores = new ArrayList<>();
        for (int i = 0; i < lineas.size(); i++) {
            String l = lineas.get(i).replace("﻿", "");
            if (l.trim().isEmpty() || (i == 0 && l.trim().equalsIgnoreCase(CABECERA))) {
                continue;
            }
            String[] c = l.split("\t", -1);
            try {
                if (c.length != 3) {
                    throw new ErrorApp(Txt.ERR_LINEA_CAMPOS, c.length);
                }
                alta(Tecnico.crear(c[0], c[1], c[2]));
            } catch (ErrorApp e) {
                errores.add(I18n.t(Txt.ERR_LINEA, i + 1, e.getLocalizedMessage()));
            }
        }
        modificado = false;
        return errores;
    }

    /** Sobrescribe el fichero TSV con los datos en memoria (escritura atómica vía fichero temporal). */
    public void guardar() throws ErrorApp {
        try {
            Path dir = fichero.toAbsolutePath().getParent();
            Files.createDirectories(dir);
            Path tmp = Files.createTempFile(dir, "tecnicos", ".tmp");
            try (BufferedWriter w = Files.newBufferedWriter(tmp, StandardCharsets.UTF_8)) {
                w.write(CABECERA);
                w.newLine();
                for (Tecnico t : tecnicos.values()) {
                    w.write(t.getDni() + "\t" + t.getNombre() + "\t" + t.getTelefono());
                    w.newLine();
                }
            }
            try {
                Files.move(tmp, fichero, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException e) {
                Files.move(tmp, fichero, StandardCopyOption.REPLACE_EXISTING);
            }
            modificado = false;
        } catch (IOException e) {
            throw new ErrorApp(Txt.ERR_GUARDAR, fichero, e.toString());
        }
    }
}
