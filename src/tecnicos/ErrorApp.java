package tecnicos;

/**
 * Error de la aplicación. No guarda un texto fijo sino la clave del mensaje y sus
 * argumentos, de modo que el mensaje se muestra siempre en el idioma activo.
 */
public class ErrorApp extends Exception {

    private static final long serialVersionUID = 1L;

    private final Txt clave;
    private final Object[] args;

    public ErrorApp(Txt clave, Object... args) {
        super(clave.name());
        this.clave = clave;
        this.args = args;
    }

    public Txt getClave() {
        return clave;
    }

    public Object[] getArgs() {
        return args;
    }

    /** Mensaje traducido al idioma activo. */
    @Override
    public String getLocalizedMessage() {
        return I18n.t(clave, args);
    }
}
