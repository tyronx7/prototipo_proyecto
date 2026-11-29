package ec.edu.unl.babernow.dominio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario {

    private String telefono;
    private List<Cita> citas;

    public Cliente(int id, String nombre, String correo, String contrasena, String telefono) {
        // llamamos al constructor de la clase padre Usuario
        super(id, nombre, correo, contrasena, ROL_CLIENTE);
        validarTextoObligatorio(telefono, "telefono");
        this.telefono = telefono;
        this.citas = new ArrayList<>();
    }

    public Cita reservarCita(Barbero barbero, Servicio servicio, LocalDateTime fechaHora) {
        if (barbero == null || servicio == null || fechaHora == null) {
            throw new IllegalArgumentException("Debe indicar barbero, servicio y fecha/hora.");
        }
        if (!servicio.isActivo()) {
            throw new IllegalArgumentException("El servicio seleccionado no esta activo.");
        }
        // revisamos si el barbero esta libre a esa hora
        if (!barbero.estaDisponible(fechaHora)) {
            throw new IllegalArgumentException("El barbero ya tiene una cita en ese horario o no esta disponible.");
        }
        Cita nuevaCita = new Cita(this, barbero, servicio, fechaHora);
        nuevaCita.confirmar();
        this.citas.add(nuevaCita);
        barbero.agregarCita(nuevaCita);
        return nuevaCita;
    }

    public List<Cita> consultarCitas() {
        return this.citas;
    }

    public boolean cancelarCita(int idCita) {
        for (int i = 0; i < citas.size(); i++) {
            Cita cita = citas.get(i);
            if (cita.getIdCita() == idCita) {
                cita.cancelar();
                return true;
            }
        }
        return false;
    }

    @Override
    public String obtenerResumenPerfil() {
        return "Cliente: " + getNombre() + " | Correo: " + getCorreo()
                + " | Telefono: " + telefono + " | Citas: " + citas.size();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        validarTextoObligatorio(telefono, "telefono");
        this.telefono = telefono;
    }
}
