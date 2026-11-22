package com.plazmodrive.api.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VehiculoTest {

    @Test
    void debeGuardarYRecuperarDatosDelVehiculo() {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca("ABC123");
        vehiculo.setMarca("Toyota");
        vehiculo.setModelo("Corolla");
        vehiculo.setColor("Blanco");

        assertEquals("ABC123", vehiculo.getPlaca());
        assertEquals("Toyota", vehiculo.getMarca());
        assertEquals("Corolla", vehiculo.getModelo());
        assertEquals("Blanco", vehiculo.getColor());
    }

    @Test
    void debeTenerEstadoDisponiblePorDefecto() {
        Vehiculo vehiculo = new Vehiculo();

        assertEquals("DISPONIBLE", vehiculo.getEstado());
    }
}