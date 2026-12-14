package com.example.tienditaGaming_backend;

import com.example.tienditaGaming_backend.dto.AuthResponse;
import com.example.tienditaGaming_backend.dto.LoginRequest;
import com.example.tienditaGaming_backend.dto.RegistroRequest;
import com.example.tienditaGaming_backend.error.CorreoDuplicadoException;
import com.example.tienditaGaming_backend.error.CredencialesInvalidasException;
import com.example.tienditaGaming_backend.model.Rol;
import com.example.tienditaGaming_backend.service.AuthService;
import com.example.tienditaGaming_backend.service.TokenService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Autowired
    private TokenService tokens;

    @Test
    void registraUsuarioYEntregaToken() {
        AuthResponse respuesta = authService.registrar(new RegistroRequest(
                "Ana Perez", "ana.registro@duoc.cl", "clave123", "+56911111111",
                "Metropolitana", "Providencia"));

        assertNotNull(respuesta.token());
        assertEquals(Rol.CLIENTE, respuesta.rol());
        assertEquals("ana.registro@duoc.cl", respuesta.correo());
    }

    @Test
    void noPermiteCorreoDuplicado() {
        authService.registrar(new RegistroRequest(
                "Ana Dos", "ana.duplicada@duoc.cl", "clave123", null,
                "Metropolitana", "Providencia"));

        assertThrows(CorreoDuplicadoException.class, () -> authService.registrar(new RegistroRequest(
                "Ana Tres", "ana.duplicada@duoc.cl", "clave123", null,
                "Metropolitana", "Providencia")));
    }

    @Test
    void loginCorrectoDevuelveTokenYLoginIncorrectoFalla() {
        AuthResponse respuesta = authService.iniciarSesion(new LoginRequest("admin@duoc.cl", "Admin123"));
        assertEquals(Rol.ADMIN, respuesta.rol());
        assertEquals("Administrador", respuesta.nombre());

        assertThrows(CredencialesInvalidasException.class,
                () -> authService.iniciarSesion(new LoginRequest("admin@duoc.cl", "malaclave")));
    }

    @Test
    void elTokenRecuperaLaSesionYUnoInventadoNo() {
        AuthResponse respuesta = authService.iniciarSesion(new LoginRequest("admin@duoc.cl", "Admin123"));

        TokenService.Sesion sesion = tokens.leer("Bearer " + respuesta.token()).orElseThrow();
        assertEquals("admin@duoc.cl", sesion.correo());
        assertTrue(tokens.leer("token-inventado").isEmpty());
    }
}
