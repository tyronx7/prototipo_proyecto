package ec.edu.unl.babernow.dominio;

import java.time.LocalDateTime;
import java.util.List;

public class Cita {

    public static final String ESTADO_PENDIENTE = "PENDIENTE";
    public static final String ESTADO_CONFIRMADA = "CONFIRMADA";
    public static final String ESTADO_CANCELADA = "CANCELADA";

    // cuenta cuantas citas se han creado en total
    private static int contadorCitas = 0;

    private int idCita;
    private LocalDateTime fechaHora;
    private String estado = ESTADO_PENDIENTE;
    private Cliente cliente;
    private Barbero barbero;
    private Servicio servicio;

    public Cita(Cliente cliente, Barbero barbero, Servicio servicio, LocalDateTime fechaHora) {
        if (cliente == null || barbero == null || servicio == null || fechaHora == null) {
            throw new IllegalArgumentException("Los datos de la cita no pueden ser nulos.");
        }
        if (fechaHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha y hora de la cita no puede ser en el pasado.");
        }
        // aumentamos el contador cada vez que se crea una cita nueva
        contadorCitas++;
        this.idCita = contadorCitas;
        this.estado = ESTADO_PENDIENTE;
        this.cliente = cliente;
        this.barbero = barbero;
        this.servicio = servicio;
        this.fechaHora = fechaHora;
    }

    public void confirmar() {
        if (estado.equals(ESTADO_CANCELADA)) {
            throw new IllegalArgumentException("No se puede confirmar una cita cancelada.");
        }
        this.estado = ESTADO_CONFIRMADA;
    }

    public void cancelar() {
        this.estado = ESTADO_CANCELADA;
    }

    public boolean validarDisponibilidad(List<Cita> citasExistentes) {
        for (int i = 0; i < citasExistentes.size(); i++) {
            Cita otra = citasExistentes.get(i);
            boolean mismoBarbero = otra.getBarbero().getIdBarbero() == this.barbero.getIdBarbero();
            boolean activa = !otra.getEstado().equals(ESTADO_CANCELADA);
            if (otra != this && mismoBarbero && activa && otra.getFechaHora().equals(this.fechaHora)) {
                return false;
            }
        }
        return true;
    }

    public String generarComprobante() {
        return "Cita #" + idCita + " | Cliente: " + cliente.getNombre()
                + " | Barbero: " + barbero.getNombre()
                + " | Servicio: " + servicio.getNombre()
                + " | Precio: $" + servicio.getPrecio()
                + " | Fecha: " + fechaHora
                + " | Estado: " + estado;
    }

    public static int getContadorCitas() {
        return contadorCitas;
    }

    public int getIdCita() {
        return idCita;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Barbero getBarbero() {
        return barbero;
    }

    public Servicio getServicio() {
        return servicio;
    }
}
