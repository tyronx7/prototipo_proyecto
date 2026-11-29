package ec.edu.unl.babernow.negocio;

import ec.edu.unl.babernow.dominio.Administrador;
import ec.edu.unl.babernow.dominio.Barbero;
import ec.edu.unl.babernow.dominio.Cita;
import ec.edu.unl.babernow.dominio.Cliente;
import ec.edu.unl.babernow.dominio.Negocio;
import ec.edu.unl.babernow.dominio.Servicio;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GestorBaberNow {

    private List<Cliente> clientes;
    private List<Negocio> negocios;
    private List<Cita> todasLasCitas;

    public GestorBaberNow() {
        clientes = new ArrayList<>();
        negocios = new ArrayList<>();
        todasLasCitas = new ArrayList<>();
    }

    public void cargarDatosIniciales() {
        Administrador admin = new Administrador(1, "Luis Armijos", "luis@babernow.com", "admin123", "Propietario");
        Negocio negocio = new Negocio(1, "Barberia Loja Style", "Av. Universitaria y Miguel Riofrio", "0723456789", "09:00 - 20:00");
        admin.setNegocio(negocio);
        admin.gestionarBarberos(new Barbero(1, "Marco Torres", "Fade"));
        admin.gestionarBarberos(new Barbero(2, "Andres Leon", "Barba"));
        admin.gestionarServicios(new Servicio(1, "Corte clasico", 5.0, 30));
        admin.gestionarServicios(new Servicio(2, "Arreglo de barba", 3.5, 20));
        admin.gestionarServicios(new Servicio(3, "Corte y barba", 8.0, 45));
        negocios.add(negocio);
    }

    public Cliente registrarCliente(int id, String nombre, String correo, String contrasena, String telefono) {
        Cliente nuevo = new Cliente(id, nombre, correo, contrasena, telefono);
        // revisamos que no exista otro cliente con el mismo id
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                throw new IllegalArgumentException("Ya existe un cliente con ese id.");
            }
        }
        clientes.add(nuevo);
        return nuevo;
    }

    public Servicio registrarServicio(Negocio negocio, int id, String nombre, double precio, int duracion) {
        Servicio servicio = new Servicio(id, nombre, precio, duracion);
        negocio.agregarServicio(servicio);
        return servicio;
    }

    public Cita reservarCita(Cliente cliente, Barbero barbero, Servicio servicio, LocalDateTime fechaHora) {
        Cita cita = cliente.reservarCita(barbero, servicio, fechaHora);
        // verificamos contra todas las citas del sistema
        if (!cita.validarDisponibilidad(todasLasCitas)) {
            cita.cancelar();
            throw new IllegalArgumentException("Ya existe una cita para ese barbero en ese horario.");
        }
        todasLasCitas.add(cita);
        return cita;
    }

    public boolean cancelarCita(Cliente cliente, int idCita) {
        return cliente.cancelarCita(idCita);
    }

    public Cliente buscarCliente(int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public List<Negocio> getNegocios() {
        return negocios;
    }

    public List<Cita> getTodasLasCitas() {
        return todasLasCitas;
    }
}
