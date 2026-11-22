package com.plazmodrive.api.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void debeGuardarYRecuperarDatosDelUsuario() {
        Usuario usuario = new Usuario();
        usuario.setNombres("Hamilton");
        usuario.setApellidos("Casas Rios");
        usuario.setCedula("1234567");

        assertEquals("Hamilton", usuario.getNombres());
        assertEquals("Casas Rios", usuario.getApellidos());
        assertEquals("1234567", usuario.getCedula());
    }

    @Test
    void debeTenerRolUsuarioPorDefecto() {
        Usuario usuario = new Usuario();

        assertEquals("USUARIO", usuario.getRol());
    }
}