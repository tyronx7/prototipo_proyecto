package ec.edu.unl.babernow.negocio;

import ec.edu.unl.babernow.dominio.Administrador;
import ec.edu.unl.babernow.dominio.Barbero;
import ec.edu.unl.babernow.dominio.Cita;
import ec.edu.unl.babernow.dominio.Cliente;
import ec.edu.unl.babernow.dominio.Negocio;
import ec.edu.unl.babernow.dominio.Servicio;
import ec.edu.unl.babernow.dominio.Usuario;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestorBaberNow {

    // lista de la superclase: guarda clientes y administradores juntos (polimorfismo)
    private final List<Usuario> usuarios;
    private final List<Negocio> negocios;

    public GestorBaberNow() {
        usuarios = new ArrayList<>();
        negocios = new ArrayList<>();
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
        // guardamos al administrador para que no se pierda al terminar el metodo
        usuarios.add(admin);
        negocios.add(negocio);
    }

    public Cliente registrarCliente(int id, String nombre, String correo, String contrasena, String telefono) {
        Cliente nuevo = new Cliente(id, nombre, correo, contrasena, telefono);
        // revisamos que no exista otro usuario con el mismo id o el mismo correo
        validarUsuarioNuevo(nuevo);
        usuarios.add(nuevo);
        return nuevo;
    }

    // el id y el correo identifican a cada usuario (clientes y administradores)
    private void validarUsuarioNuevo(Usuario nuevo) {
        for (Usuario u : usuarios) {
            if (u.getId() == nuevo.getId()) {
                throw new IllegalArgumentException("Ya existe un usuario con ese id.");
            }
            if (u.getCorreo().equalsIgnoreCase(nuevo.getCorreo())) {
                throw new IllegalArgumentException("Ya existe un usuario con ese correo.");
            }
        }
    }

    public Servicio registrarServicio(Negocio negocio, int id, String nombre, double precio, int duracion) {
        if (negocio == null) {
            throw new IllegalArgumentException("Debe indicar el negocio.");
        }
        Servicio servicio = new Servicio(id, nombre, precio, duracion);
        negocio.agregarServicio(servicio);
        return servicio;
    }

    public Cita reservarCita(Cliente cliente, Barbero barbero, Servicio servicio, LocalDateTime fechaHora) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente valido.");
        }
        // Cliente.reservarCita revisa que el barbero este libre durante todo el servicio
        // y registra la cita en el cliente y en la agenda del barbero (una sola fuente de verdad)
        return cliente.reservarCita(barbero, servicio, fechaHora);
    }

    public boolean cancelarCita(Cliente cliente, int idCita) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debe seleccionar un cliente valido.");
        }
        return cliente.cancelarCita(idCita);
    }

    public Cliente buscarCliente(int id) {
        for (Usuario u : usuarios) {
            // solo devolvemos al usuario si realmente es un Cliente
            if (u.getId() == id && u instanceof Cliente) {
                return (Cliente) u;
            }
        }
        return null;
    }

    public List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

    public List<Cliente> getClientes() {
        // se arma desde la lista de usuarios para no duplicar datos
        List<Cliente> clientes = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u instanceof Cliente) {
                clientes.add((Cliente) u);
            }
        }
        return clientes;
    }

    public List<Negocio> getNegocios() {
        return Collections.unmodifiableList(negocios);
    }

    public List<Cita> getTodasLasCitas() {
        // se arma con las citas de cada cliente, asi nunca se desincroniza
        List<Cita> todas = new ArrayList<>();
        for (Cliente c : getClientes()) {
            todas.addAll(c.consultarCitas());
        }
        return todas;
    }
}

