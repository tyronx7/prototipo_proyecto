package ec.edu.unl.babernow.dominio;

public class Administrador extends Usuario {

    private String cargo;
    private Negocio negocio;

    public Administrador(int id, String nombre, String correo, String contrasena, String cargo) {
        // llamamos al constructor de la clase padre Usuario
        super(id, nombre, correo, contrasena, ROL_ADMINISTRADOR);
        validarTextoObligatorio(cargo, "cargo");
        this.cargo = cargo;
    }

    public void gestionarServicios(Servicio servicio) {
        revisarNegocio();
        negocio.agregarServicio(servicio);
    }

    public void gestionarBarberos(Barbero barbero) {
        revisarNegocio();
        negocio.asignarBarbero(barbero);
    }

    public void gestionarHorarios(String horarioAtencion) {
        revisarNegocio();
        negocio.actualizarHorario(horarioAtencion);
    }

    // el administrador solo puede trabajar si tiene un negocio asignado
    private void revisarNegocio() {
        if (negocio == null) {
            throw new IllegalArgumentException("El administrador no tiene un negocio asignado.");
        }
    }

    @Override
    public String obtenerResumenPerfil() {
        String nombreNegocio = "sin negocio";
        if (negocio != null) {
            nombreNegocio = negocio.getNombre();
        }
        return "Administrador: " + getNombre() + " | Correo: " + getCorreo()
                + " | Cargo: " + cargo + " | Negocio: " + nombreNegocio;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        validarTextoObligatorio(cargo, "cargo");
        this.cargo = cargo;
    }

    public Negocio getNegocio() {
        return negocio;
    }

    public void setNegocio(Negocio negocio) {
        this.negocio = negocio;
    }
}
