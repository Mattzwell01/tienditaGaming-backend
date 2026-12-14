package com.example.tienditaGaming_backend;

import com.example.tienditaGaming_backend.config.GuardAdmin;
import com.example.tienditaGaming_backend.model.Rol;
import com.example.tienditaGaming_backend.service.TokenService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

// El panel de administracion no puede depender solo del frontend: la API tiene
// que rechazar las escrituras si quien llama no es administrador.
@SpringBootTest
class GuardAdminTest {

    @Autowired
    TokenService tokens;

    private GuardAdmin guard() {
        return new GuardAdmin(tokens);
    }

    private String tokenDe(Rol rol) {
        return tokens.emitir(1L, "Usuario de prueba", "prueba@duoc.cl", rol);
    }

    private MockHttpServletResponse invocar(String metodo, String ruta, String token) throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest(metodo, ruta);
        if (token != null) {
            request.addHeader("Authorization", "Bearer " + token);
        }
        MockHttpServletResponse response = new MockHttpServletResponse();
        boolean permitido = guard().preHandle(request, response, new Object());
        if (!permitido) {
            return response;
        }
        // Si el guard deja pasar, la respuesta no debe traer error.
        response.setStatus(200);
        return response;
    }

    @Test
    void elCatalogoSePuedeVerSinSesion() throws Exception {
        assertEquals(200, invocar("GET", "/api/productos", null).getStatus());
    }

    @Test
    void sinTokenNoSePuedeCrearProducto() throws Exception {
        assertEquals(401, invocar("POST", "/api/productos", null).getStatus());
    }

    @Test
    void unClienteNoPuedeCrearProducto() throws Exception {
        assertEquals(403, invocar("POST", "/api/productos", tokenDe(Rol.CLIENTE)).getStatus());
    }

    @Test
    void unAdministradorSiPuedeCrearProducto() throws Exception {
        assertEquals(200, invocar("POST", "/api/productos", tokenDe(Rol.ADMIN)).getStatus());
    }

    @Test
    void unClienteNoPuedeEditarProducto() throws Exception {
        assertEquals(403, invocar("PUT", "/api/productos/1", tokenDe(Rol.CLIENTE)).getStatus());
    }

    @Test
    void unAdministradorSiPuedeEliminarProducto() throws Exception {
        assertEquals(200, invocar("DELETE", "/api/productos/1", tokenDe(Rol.ADMIN)).getStatus());
    }

    @Test
    void elListadoDeUsuariosPideAdministrador() throws Exception {
        assertEquals(401, invocar("GET", "/api/usuarios", null).getStatus());
        assertEquals(403, invocar("GET", "/api/usuarios", tokenDe(Rol.CLIENTE)).getStatus());
        assertEquals(200, invocar("GET", "/api/usuarios", tokenDe(Rol.ADMIN)).getStatus());
    }

    @Test
    void elTokenVencidoOInvalidoSeRechaza() throws Exception {
        assertEquals(401, invocar("POST", "/api/productos", "token-que-no-existe").getStatus());
    }
}
