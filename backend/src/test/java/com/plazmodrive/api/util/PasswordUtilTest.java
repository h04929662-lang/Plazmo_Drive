package com.plazmodrive.api.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilTest {

    @Test
    void debeGenerarHashDeLaContrasena() {
        String hash = PasswordUtil.hash("Plazmo2026");

        assertNotNull(hash);
        assertTrue(hash.contains(":"));
        assertNotEquals("Plazmo2026", hash);
    }

    @Test
    void debeVerificarLaContrasenaCorrecta() {
        String hash = PasswordUtil.hash("Plazmo2026");

        assertTrue(PasswordUtil.verify("Plazmo2026", hash));
    }

    @Test
    void debeRechazarUnaContrasenaIncorrecta() {
        String hash = PasswordUtil.hash("Plazmo2026");

        assertFalse(PasswordUtil.verify("OtraClave2026", hash));
    }

    @Test
    void debeGenerarHashesDiferentesParaLaMismaContrasena() {
        String hash1 = PasswordUtil.hash("Plazmo2026");
        String hash2 = PasswordUtil.hash("Plazmo2026");

        assertNotEquals(hash1, hash2);
    }
}
