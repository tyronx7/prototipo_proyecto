package ec.edu.unl.babernow.dominio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Negocio {

    private int idNegocio;
    private String nombre;
    private String direccion;
    private String telefono;
    private String horarioAtencion;
    private List<Servicio> servicios;
    private List<Barbero> barberos;

    public Negocio(int idNegocio, String nombre, String direccion, String telefono, String horarioAtencion) {
        if (idNegocio <= 0) {
            throw new IllegalArgumentException("El id del negocio debe ser mayor que cero.");
        }
        validarTexto(nombre, "nombre");
        validarTexto(direccion, "direccion");
        validarTexto(telefono, "telefono");
        validarTexto(horarioAtencion, "horario de atencion");
        this.idNegocio = idNegocio;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.horarioAtencion = horarioAtencion;
        this.servicios = new ArrayList<>();
        this.barberos = new ArrayList<>();
    }

    private void validarTexto(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacio.");
        }
    }

    public void agregarServicio(Servicio servicio) {
        if (servicio == null) {
            throw new IllegalArgumentException("El servicio no puede ser nulo.");
        }
        servicios.add(servicio);
    }

    public void asignarBarbero(Barbero barbero) {
        if (barbero == null) {
            throw new IllegalArgumentException("El barbero no puede ser nulo.");
        }
        // revisamos que el barbero no este repetido
        for (Barbero b : barberos) {
            if (b.getIdBarbero() == barbero.getIdBarbero()) {
                throw new IllegalArgumentException("El barbero ya esta asignado a este negocio.");
            }
        }
        barberos.add(barbero);
    }

    public boolean consultarDisponibilidad(Barbero barbero, LocalDateTime fechaHora) {
        if (barbero == null || fechaHora == null) {
            throw new IllegalArgumentException("Debe indicar barbero y fecha/hora.");
        }
        return barbero.estaDisponible(fechaHora);
    }

    public void actualizarHorario(String nuevoHorario) {
        validarTexto(nuevoHorario, "horario de atencion");
        this.horarioAtencion = nuevoHorario;
    }

    public List<Servicio> getServicios() {
        return servicios;
    }

    public List<Barbero> getBarberos() {
        return barberos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getHorarioAtencion() {
        return horarioAtencion;
    }
}
