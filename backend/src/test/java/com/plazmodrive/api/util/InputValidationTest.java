package com.plazmodrive.api.util;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class InputValidationTest {

    @Test
    void cedulaSoloAceptaDigitosAscii() {
        assertTrue(InputValidation.isDigits("0012345"));
        assertFalse(InputValidation.isDigits("12A45"));
        assertFalse(InputValidation.isDigits("12 45"));
        assertFalse(InputValidation.isDigits(""));
        assertFalse(InputValidation.isDigits(null));
    }

    @Test
    void fechaNacimientoNoPuedeSerFutura() {
        assertTrue(InputValidation.isValidBirthDate(LocalDate.now()));
        assertTrue(InputValidation.isValidBirthDate(LocalDate.now().minusDays(1)));
        assertFalse(InputValidation.isValidBirthDate(LocalDate.now().plusDays(1)));
        assertFalse(InputValidation.isValidBirthDate(null));
    }

    @Test
    void anioVehiculoRespetaLimitesYEsOpcional() {
        assertTrue(InputValidation.isValidVehicleYear(null));
        assertTrue(InputValidation.isValidVehicleYear(1900));
        assertTrue(InputValidation.isValidVehicleYear(2100));
        assertFalse(InputValidation.isValidVehicleYear(1899));
        assertFalse(InputValidation.isValidVehicleYear(2101));
    }

    @Test
    void textosRespetanLongitudMaximaSinRechazarAcentos() {
        assertTrue(InputValidation.fitsTextLimit("José María"));
        assertTrue(InputValidation.fitsTextLimit("x".repeat(InputValidation.MAX_TEXT_LENGTH)));
        assertFalse(InputValidation.fitsTextLimit("x".repeat(InputValidation.MAX_TEXT_LENGTH + 1)));
        assertTrue(InputValidation.fitsTextLimit(null));
    }

    @Test
    void rangoDeReservaPermiteMismoDiaPeroRechazaOrdenInvalido() {
        LocalDate dia = LocalDate.of(2026, 12, 20);
        assertTrue(InputValidation.isValidReservationRange(dia, dia));
        assertTrue(InputValidation.isValidReservationRange(dia, dia.plusDays(1)));
        assertFalse(InputValidation.isValidReservationRange(dia.plusDays(1), dia));
        assertFalse(InputValidation.isValidReservationRange(null, dia));
    }
}
