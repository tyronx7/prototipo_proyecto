package ec.edu.unl.babernow.dominio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Barbero {

    private int idBarbero;
    private String nombre;
    private String especialidad;
    private boolean activo = true;
    private List<Cita> agenda;

    public Barbero(int idBarbero, String nombre, String especialidad) {
        if (idBarbero <= 0) {
            throw new IllegalArgumentException("El id del barbero debe ser mayor que cero.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo nombre no puede estar vacio.");
        }
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo especialidad no puede estar vacio.");
        }
        this.idBarbero = idBarbero;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.activo = true;
        this.agenda = new ArrayList<>();
    }

    public List<Cita> consultarAgenda() {
        return this.agenda;
    }

    public void actualizarDisponibilidad(boolean activo) {
        this.activo = activo;
    }

    public boolean estaDisponible(LocalDateTime fechaHora) {
        if (!this.activo || fechaHora == null) {
            return false;
        }
        // recorremos las citas para ver si el barbero ya esta ocupado a esa hora
        for (int i = 0; i < agenda.size(); i++) {
            Cita c = agenda.get(i);
            if (!c.getEstado().equals(Cita.ESTADO_CANCELADA) && c.getFechaHora().equals(fechaHora)) {
                return false;
            }
        }
        return true;
    }

    public void agregarCita(Cita cita) {
        if (cita != null) {
            agenda.add(cita);
        }
    }

    public int getIdBarbero() {
        return idBarbero;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public boolean isActivo() {
        return activo;
    }
}
