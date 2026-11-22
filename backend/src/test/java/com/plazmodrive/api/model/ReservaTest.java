package com.plazmodrive.api.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    void debeGuardarYRecuperarDatosDeLaReserva() {
        Reserva reserva = new Reserva();
        Usuario usuario = new Usuario();
        Vehiculo vehiculo = new Vehiculo();

        LocalDate inicio = LocalDate.of(2026, 11, 22);
        LocalDate fin = LocalDate.of(2026, 11, 25);

        reserva.setUsuario(usuario);
        reserva.setVehiculo(vehiculo);
        reserva.setFechaInicio(inicio);
        reserva.setFechaFin(fin);

        assertSame(usuario, reserva.getUsuario());
        assertSame(vehiculo, reserva.getVehiculo());
        assertEquals(inicio, reserva.getFechaInicio());
        assertEquals(fin, reserva.getFechaFin());
    }

    @Test
    void debeTenerEstadoActivaPorDefecto() {
        Reserva reserva = new Reserva();

        assertEquals("ACTIVA", reserva.getEstado());
    }
}