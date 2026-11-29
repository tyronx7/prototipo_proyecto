package ec.edu.unl.babernow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ec.edu.unl.babernow.dominio.Barbero;
import ec.edu.unl.babernow.dominio.Cita;
import ec.edu.unl.babernow.dominio.Cliente;
import ec.edu.unl.babernow.dominio.Servicio;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

public class BaberNowTest {

    private LocalDateTime manana() {
        return LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
    }

    @Test
    public void testCP01RegistroClienteValido() {
        Cliente c = new Cliente(1, "Ana Jaramillo", "ana@correo.com", "clave123", "0991234567");
        assertEquals("Ana Jaramillo", c.getNombre());
        assertEquals(Cliente.ROL_CLIENTE, c.getRol());
    }

    @Test
    public void testCP02RegistroClienteNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Cliente(1, "", "ana@correo.com", "clave123", "0991234567");
        });
    }

    @Test
    public void testCP03RegistroServicioValido() {
        Servicio s = new Servicio(1, "Corte clasico", 5.0, 30);
        assertEquals(5.0, s.getPrecio());
        assertTrue(s.isActivo());
    }

    @Test
    public void testCP04RegistroServicioPrecioInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Servicio(1, "Corte", 0, 30);
        });
    }

    @Test
    public void testCP05ReservaHorarioDisponible() {
        Cliente c = new Cliente(1, "Ana Jaramillo", "ana@correo.com", "clave123", "0991234567");
        Barbero b = new Barbero(1, "Marco Torres", "Fade");
        Servicio s = new Servicio(1, "Corte clasico", 5.0, 30);
        Cita cita = c.reservarCita(b, s, manana());
        assertEquals(Cita.ESTADO_CONFIRMADA, cita.getEstado());
        assertEquals(1, c.consultarCitas().size());
    }

    @Test
    public void testCP06ReservaDuplicada() {
        Cliente c = new Cliente(1, "Ana Jaramillo", "ana@correo.com", "clave123", "0991234567");
        Barbero b = new Barbero(1, "Marco Torres", "Fade");
        Servicio s = new Servicio(1, "Corte clasico", 5.0, 30);
        c.reservarCita(b, s, manana());
        assertThrows(IllegalArgumentException.class, () -> {
            c.reservarCita(b, s, manana());
        });
    }

    @Test
    public void testCP07CancelacionCita() {
        Cliente c = new Cliente(1, "Ana Jaramillo", "ana@correo.com", "clave123", "0991234567");
        Barbero b = new Barbero(1, "Marco Torres", "Fade");
        Servicio s = new Servicio(1, "Corte clasico", 5.0, 30);
        Cita cita = c.reservarCita(b, s, manana());
        assertTrue(c.cancelarCita(cita.getIdCita()));
        assertEquals(Cita.ESTADO_CANCELADA, cita.getEstado());
    }
}
