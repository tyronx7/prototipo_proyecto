package ec.edu.unl.babernow.dominio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Barbero {

    // minutos que se revisan cuando solo se consulta una hora (sin servicio)
    private static final int DURACION_CONSULTA_MINUTOS = 1;

    private int idBarbero;
    private String nombre;
    private String especialidad;
    private boolean activo = true;
    // final: la agenda no se reemplaza, solo se le agregan citas
    private final List<Cita> agenda;

    public Barbero(int idBarbero, String nombre, String especialidad) {
        if (idBarbero <= 0) {
            throw new IllegalArgumentException("El id del barbero debe ser mayor que cero.");
        }
        validarTexto(nombre, "nombre");
        validarTexto(especialidad, "especialidad");
        this.idBarbero = idBarbero;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.agenda = new ArrayList<>();
    }

    // la misma regla se usa para el nombre y la especialidad
    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacio.");
        }
    }

    public List<Cita> consultarAgenda() {
        // devolvemos una vista de solo lectura para proteger la agenda interna
        return Collections.unmodifiableList(agenda);
    }

    public void actualizarDisponibilidad(boolean activo) {
        this.activo = activo;
    }

    // consulta rapida: ¿el barbero esta libre en este momento exacto?
    public boolean estaDisponible(LocalDateTime fechaHora) {
        return estaDisponible(fechaHora, DURACION_CONSULTA_MINUTOS);
    }

    // version completa: ¿esta libre durante toda la duracion del servicio?
    public boolean estaDisponible(LocalDateTime fechaHora, int duracionMinutos) {
        if (duracionMinutos <= 0) {
            throw new IllegalArgumentException("La duracion debe ser mayor que cero.");
        }
        if (!this.activo || fechaHora == null) {
            return false;
        }
        LocalDateTime finNueva = fechaHora.plusMinutes(duracionMinutos);
        // recorremos las citas para ver si el barbero ya esta ocupado a esa hora
        for (Cita c : agenda) {
            if (Cita.ESTADO_CANCELADA.equals(c.getEstado())) {
                continue; // las canceladas liberan el horario
            }
            LocalDateTime inicio = c.getFechaHora();
            LocalDateTime fin = inicio.plusMinutes(c.getServicio().getDuracionMinutos());
            // hay choque si los dos intervalos se cruzan
            if (fechaHora.isBefore(fin) && inicio.isBefore(finNueva)) {
                return false;
            }
        }
        return true;
    }

    // sin public: solo las clases del paquete dominio (Cliente) pueden usarlo
    void agregarCita(Cita cita) {
        if (cita == null) {
            throw new IllegalArgumentException("La cita no puede ser nula.");
        }
        if (cita.getBarbero() != this) {
            throw new IllegalArgumentException("La cita pertenece a otro barbero.");
        }
        agenda.add(cita);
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
