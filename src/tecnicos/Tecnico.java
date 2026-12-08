package tecnicos;

/** Registro gestionado por la aplicación (nº 45): un técnico. La clave primaria es el DNI. */
public class Tecnico {

    private final String dni;
    private final String nombre;
    private final String telefono;

    public Tecnico(String dni, String nombre, String telefono) {
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    /**
     * Crea un técnico a partir de lo que ha escrito el usuario, validando y
     * normalizando los tres campos.
     */
    public static Tecnico crear(String dni, String nombre, String telefono) throws ErrorApp {
        return new Tecnico(Validador.dni(dni), Validador.nombre(nombre), Validador.telefono(telefono));
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public boolean mismosDatos(Tecnico o) {
        return dni.equals(o.dni) && nombre.equals(o.nombre) && telefono.equals(o.telefono);
    }
}
