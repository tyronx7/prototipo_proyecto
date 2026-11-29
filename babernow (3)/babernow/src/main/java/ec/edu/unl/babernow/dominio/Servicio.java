package ec.edu.unl.babernow.dominio;

public class Servicio {

    public static final int DURACION_MINIMA_MINUTOS = 15;

    private int idServicio;
    private String nombre;
    private double precio;
    private int duracionMinutos;
    private boolean activo;
    
    public Servicio(int idServicio, String nombre, double precio, int duracionMinutos) {
        if (idServicio <= 0) {
            throw new IllegalArgumentException("El id del servicio debe ser mayor que cero.");
        }
        validarNombre(nombre);
        validarPrecio(precio);
        validarDuracion(duracionMinutos);
        this.idServicio = idServicio;
        this.nombre = nombre;
        this.precio = precio;
        this.duracionMinutos = duracionMinutos;
        this.activo = true;
    }

    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo nombre no puede estar vacio.");
        }
    }

    private void validarDuracion(int duracionMinutos) {
        if ( duracionMinutos < DURACION_MINIMA_MINUTOS) {
            throw new IllegalArgumentException("La duracion debe ser de al menos " + DURACION_MINIMA_MINUTOS + " minutos.");
        }
    }

    public void actualizarDatos(String nombre, double precio, int duracionMinutos) {
        validarNombre(nombre);
        validarPrecio(precio);
        validarDuracion(duracionMinutos);
        this.nombre = nombre;
        this.precio = precio;
        this.duracionMinutos = duracionMinutos;
    }

    public boolean validarPrecio(double precio) {
        // revisamos que el precio no sea 0 o negativo
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio del servicio debe ser mayor que cero.");
        }
        return true;
    }

    public void activar() {
    this.activo = true;
    }
    
    public void desactivar() {
        this.activo = false;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        validarPrecio(precio);
        this.precio = precio;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public boolean isActivo() {
        return activo;
    }
}
