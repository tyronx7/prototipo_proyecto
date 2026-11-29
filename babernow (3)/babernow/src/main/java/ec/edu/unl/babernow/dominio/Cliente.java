package ec.edu.unl.babernow.dominio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cliente extends Usuario {

    private String telefono;
    // final: la lista no se reemplaza, solo se le agregan citas
    private final List<Cita> citas;

    public Cliente(int id, String nombre, String correo, String contrasena, String telefono) {
        // llamamos al constructor de la clase padre Usuario
        super(id, nombre, correo, contrasena, ROL_CLIENTE);
        validarTelefono(telefono);
        this.telefono = telefono.trim();
        this.citas = new ArrayList<>();
    }

    public Cita reservarCita(Barbero barbero, Servicio servicio, LocalDateTime fechaHora) {
        // cada dato se valida por separado para dar un mensaje claro
        if (barbero == null) {
            throw new IllegalArgumentException("Debe seleccionar un barbero valido.");
        }
        if (servicio == null) {
            throw new IllegalArgumentException("Debe seleccionar un servicio valido.");
        }
        if (fechaHora == null) {
            throw new IllegalArgumentException("Debe indicar la fecha y hora de la cita.");
        }
        if (!servicio.isActivo()) {
            throw new IllegalArgumentException("El servicio seleccionado no esta activo.");
        }
        // revisamos si el barbero esta libre durante toda la duracion del servicio
        if (!barbero.estaDisponible(fechaHora, servicio.getDuracionMinutos())) {
            throw new IllegalArgumentException("El barbero ya tiene una cita en ese horario o no esta disponible.");
        }
        Cita nuevaCita = new Cita(this, barbero, servicio, fechaHora);
        nuevaCita.confirmar();
        citas.add(nuevaCita);
        barbero.agregarCita(nuevaCita);
        return nuevaCita;
    }

    public List<Cita> consultarCitas() {
        // devolvemos una vista de solo lectura para proteger la lista interna
        return Collections.unmodifiableList(citas);
    }

    public boolean cancelarCita(int idCita) {
        for (Cita cita : citas) {
            if (cita.getIdCita() == idCita) {
                // si ya estaba cancelada no se vuelve a cancelar
                if (Cita.ESTADO_CANCELADA.equals(cita.getEstado())) {
                    return false;
                }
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
        validarTelefono(telefono);
        this.telefono = telefono.trim();
    }

    // la misma regla se usa en el constructor y en el setter
    private void validarTelefono(String telefono) {
        validarTextoObligatorio(telefono, "telefono");
    }
}
