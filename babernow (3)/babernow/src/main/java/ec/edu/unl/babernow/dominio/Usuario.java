package ec.edu.unl.babernow.dominio;

public abstract class Usuario {

    public static final String ROL_CLIENTE = "CLIENTE";
    public static final String ROL_ADMINISTRADOR = "ADMINISTRADOR";

    private int id;
    private String nombre;
    private String correo;
    private String contrasena;
    private String rol;
    protected boolean sesionActiva = false;

    public Usuario(int id, String nombre, String correo, String contrasena, String rol) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id del usuario debe ser mayor que cero.");
        }
        validarTextoObligatorio(nombre, "nombre");
        validarCorreo(correo);
        // revisamos que la contrasena tenga minimo 6 caracteres
        if (contrasena == null || contrasena.trim().isEmpty() || contrasena.length() < 6) {
            throw new IllegalArgumentException("La contrasena debe tener al menos 6 caracteres.");
        }
        validarTextoObligatorio(rol, "rol");
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public boolean iniciarSesion(String correo, String contrasena) {
        if (this.correo.equals(correo) && this.contrasena.equals(contrasena)) {
            this.sesionActiva = true;
            return true;
        }
        return false;
    }

    public void cerrarSesion() {
        this.sesionActiva = false;
    }

    public void actualizarDatos(String nombre, String correo) {
        // los setters ya validan los datos
        setNombre(nombre);
        setCorreo(correo);
    }

    public abstract String obtenerResumenPerfil();

    protected void validarTextoObligatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacio.");
        }
    }

    protected void validarCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty() || !correo.contains("@") || !correo.contains(".")) {
            throw new IllegalArgumentException("El correo ingresado no tiene un formato valido.");
        }
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        validarTextoObligatorio(nombre, "nombre");
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        validarCorreo(correo);
        this.correo = correo;
    }

    public String getRol() {
        return rol;
    }
}
