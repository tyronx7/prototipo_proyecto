package ec.edu.unl.babernow.vista;

import ec.edu.unl.babernow.dominio.Barbero;
import ec.edu.unl.babernow.dominio.Cita;
import ec.edu.unl.babernow.dominio.Cliente;
import ec.edu.unl.babernow.dominio.Negocio;
import ec.edu.unl.babernow.dominio.Servicio;
import ec.edu.unl.babernow.negocio.GestorBaberNow;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static GestorBaberNow gestor = new GestorBaberNow();

    public static void main(String[] args) {
        gestor.cargarDatosIniciales();
        int opcion = 0;
        while (opcion != 8) {
            System.out.println();
            System.out.println("=== MENU BABERNOW ===");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Ver barberias, servicios y barberos");
            System.out.println("3. Registrar nuevo servicio");
            System.out.println("4. Reservar cita");
            System.out.println("5. Consultar citas de un cliente");
            System.out.println("6. Cancelar cita");
            System.out.println("7. Ejecutar demostracion de casos de prueba");
            System.out.println("8. Salir");
            System.out.print("Elija una opcion: ");
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                // atrapamos el error por si el usuario escribe letras en vez de numeros
                System.out.println("Debe escribir un numero.");
                opcion = 0;
                continue;
            }
            switch (opcion) {
                case 1:
                    registrarCliente();
                    break;
                case 2:
                    verNegocios();
                    break;
                case 3:
                    registrarServicio();
                    break;
                case 4:
                    reservarCita();
                    break;
                case 5:
                    consultarCitas();
                    break;
                case 6:
                    cancelarCita();
                    break;
                case 7:
                    ejecutarDemostracion();
                    break;
                case 8:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
    }

    private static void registrarCliente() {
        try {
            System.out.print("Id: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Correo: ");
            String correo = sc.nextLine();
            System.out.print("Contrasena: ");
            String contrasena = sc.nextLine();
            System.out.print("Telefono: ");
            String telefono = sc.nextLine();
            Cliente c = gestor.registrarCliente(id, nombre, correo, contrasena, telefono);
            System.out.println("Cliente registrado: " + c.obtenerResumenPerfil());
        } catch (NumberFormatException e) {
            System.out.println("Error: el id debe ser un numero.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void verNegocios() {
        for (Negocio n : gestor.getNegocios()) {
            System.out.println("----------------------------");
            System.out.println(n.getNombre() + " | " + n.getDireccion() + " | Tel: " + n.getTelefono()
                    + " | Horario: " + n.getHorarioAtencion());
            System.out.println("Servicios:");
            for (Servicio s : n.getServicios()) {
                System.out.println("  " + s.getIdServicio() + ". " + s.getNombre() + " - $" + s.getPrecio()
                        + " - " + s.getDuracionMinutos() + " min");
            }
            System.out.println("Barberos:");
            for (Barbero b : n.getBarberos()) {
                System.out.println("  " + b.getIdBarbero() + ". " + b.getNombre() + " (" + b.getEspecialidad() + ")");
            }
        }
    }

    private static void registrarServicio() {
        try {
            Negocio negocio = gestor.getNegocios().get(0);
            System.out.print("Id del servicio: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Precio: ");
            double precio = Double.parseDouble(sc.nextLine());
            System.out.print("Duracion en minutos: ");
            int duracion = Integer.parseInt(sc.nextLine());
            gestor.registrarServicio(negocio, id, nombre, precio, duracion);
            System.out.println("Servicio registrado correctamente.");
        } catch (NumberFormatException e) {
            System.out.println("Error: debe escribir numeros validos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void reservarCita() {
        try {
            Negocio negocio = gestor.getNegocios().get(0);
            System.out.print("Id del cliente: ");
            Cliente cliente = gestor.buscarCliente(Integer.parseInt(sc.nextLine()));
            if (cliente == null) {
                System.out.println("No existe ese cliente.");
                return;
            }
            System.out.print("Id del barbero: ");
            int idBarbero = Integer.parseInt(sc.nextLine());
            Barbero barbero = null;
            for (Barbero b : negocio.getBarberos()) {
                if (b.getIdBarbero() == idBarbero) {
                    barbero = b;
                }
            }
            System.out.print("Id del servicio: ");
            int idServicio = Integer.parseInt(sc.nextLine());
            Servicio servicio = null;
            for (Servicio s : negocio.getServicios()) {
                if (s.getIdServicio() == idServicio) {
                    servicio = s;
                }
            }
            System.out.print("Fecha (aaaa-mm-dd): ");
            LocalDate fecha = LocalDate.parse(sc.nextLine());
            System.out.print("Hora (hh:mm): ");
            LocalTime hora = LocalTime.parse(sc.nextLine());
            Cita cita = gestor.reservarCita(cliente, barbero, servicio, LocalDateTime.of(fecha, hora));
            System.out.println("Reserva exitosa:");
            System.out.println(cita.generarComprobante());
        } catch (NumberFormatException e) {
            System.out.println("Error: debe escribir un numero valido.");
        } catch (DateTimeParseException e) {
            System.out.println("Error: la fecha u hora no tiene el formato correcto.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void consultarCitas() {
        try {
            System.out.print("Id del cliente: ");
            Cliente cliente = gestor.buscarCliente(Integer.parseInt(sc.nextLine()));
            if (cliente == null) {
                System.out.println("No existe ese cliente.");
                return;
            }
            List<Cita> citas = cliente.consultarCitas();
            System.out.println("Cantidad de citas: " + citas.size());
            for (Cita c : citas) {
                System.out.println(c.generarComprobante());
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: el id debe ser un numero.");
        }
    }

    private static void cancelarCita() {
        try {
            System.out.print("Id del cliente: ");
            Cliente cliente = gestor.buscarCliente(Integer.parseInt(sc.nextLine()));
            if (cliente == null) {
                System.out.println("No existe ese cliente.");
                return;
            }
            System.out.print("Id de la cita: ");
            int idCita = Integer.parseInt(sc.nextLine());
            if (gestor.cancelarCita(cliente, idCita)) {
                System.out.println("Cita cancelada.");
            } else {
                System.out.println("No se encontro la cita.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: debe escribir un numero valido.");
        }
    }

    private static void ejecutarDemostracion() {
        // usamos un gestor aparte para no mezclar con los datos del menu
        GestorBaberNow demo = new GestorBaberNow();
        demo.cargarDatosIniciales();
        Negocio negocio = demo.getNegocios().get(0);
        Barbero barbero = negocio.getBarberos().get(0);
        Servicio servicio = negocio.getServicios().get(0);
        LocalDateTime hora1 = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        LocalDateTime hora2 = hora1.plusHours(2);
        int citasAntes = Cita.getContadorCitas();

        System.out.println();
        System.out.println("=== DEMOSTRACION DE CASOS DE PRUEBA ===");

        System.out.println("CP01: Registro de cliente valido");
        Cliente cliente = demo.registrarCliente(10, "Ana Jaramillo", "ana@correo.com", "clave123", "0991234567");
        System.out.println(cliente.obtenerResumenPerfil());

        System.out.println("----------------------------");
        System.out.println("CP02: Registro de cliente con nombre vacio");
        try {
            demo.registrarCliente(11, "", "x@correo.com", "clave123", "0991234567");
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion capturada: " + e.getClass().getName());
            System.out.println("Mensaje: " + e.getMessage());
        }

        System.out.println("----------------------------");
        System.out.println("CP03: Registro de servicio valido");
        Servicio nuevo = demo.registrarServicio(negocio, 4, "Cejas", 2.0, 15);
        System.out.println("Servicio registrado: " + nuevo.getNombre() + " - $" + nuevo.getPrecio());

        System.out.println("----------------------------");
        System.out.println("CP04: Registro de servicio con precio 0 o negativo");
        try {
            demo.registrarServicio(negocio, 5, "Servicio gratis", -5.0, 30);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepcion capturada: " + e.getClass().getName());
            System.out.println("Mensaje: " + e.getMessage());
        }

        System.out.println("----------------------------");
        System.out.println("CP05: Reserva en horario disponible");
        Cita cita1 = demo.reservarCita(cliente, barbero, servicio, hora1);
        System.out.println(cita1.generarComprobante());
        System.out.println("Estado: " + cita1.getEstado());

        System.out.println("----------------------------");
        System.out.println("CP06: Reserva duplicada (mismo barbero, misma hora)");
        try {
            demo.reservarCita(cliente, barbero, servicio, hora1);
        } catch (IllegalArgumentException e) {
            System.out.println("Reserva rechazada: " + e.getMessage());
        }

        // segunda cita valida en otra hora para la pregunta 5
        Cita cita2 = demo.reservarCita(cliente, barbero, servicio, hora2);

        System.out.println("----------------------------");
        System.out.println("CP07: Cancelacion de cita");
        System.out.println("Estado antes: " + cita1.getEstado());
        demo.cancelarCita(cliente, cita1.getIdCita());
        System.out.println("Estado despues: " + cita1.getEstado());

        System.out.println("----------------------------");
        System.out.println("Pregunta de control 3: coleccion List<Servicio>");
        List<Servicio> lista = new ArrayList<>();
        lista.add(new Servicio(1, "Corte", 5.0, 30));
        lista.add(new Servicio(2, "Barba", 3.0, 20));
        lista.add(new Servicio(3, "Cejas", 2.0, 15));
        System.out.println("Tamano de la lista: " + lista.size());

        System.out.println("----------------------------");
        System.out.println("Pregunta de control 5: atributo static contadorCitas");
        System.out.println("Citas creadas en esta demostracion: " + (Cita.getContadorCitas() - citasAntes));
        System.out.println("Cita.getContadorCitas() = " + Cita.getContadorCitas());
        System.out.println("(ultima cita creada: #" + cita2.getIdCita() + ")");
    }
}
