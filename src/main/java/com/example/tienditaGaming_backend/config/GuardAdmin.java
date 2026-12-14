package com.example.tienditaGaming_backend.config;

import com.example.tienditaGaming_backend.model.Rol;
import com.example.tienditaGaming_backend.service.TokenService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Optional;

// Exige una sesion de administrador en las rutas que modifican datos.
//
// Antes el bloqueo de permisos vivia solo en el frontend (RutaProtegida), asi que
// cualquiera podia llamar la API directamente. Este guard cierra esa brecha:
//   - sin token o con token vencido -> 401
//   - con token de cliente             -> 403
//   - con token de administrador       -> pasa y la peticion sigue su curso.
//
// Solo se registra sobre /api/usuarios/** y las escrituras de /api/productos:
// el catalogo (GET /api/productos) es publico.
@Component
public class GuardAdmin implements HandlerInterceptor {

    private final TokenService tokens;

    public GuardAdmin(TokenService tokens) {
        this.tokens = tokens;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        // El navegador manda un OPTIONS (preflight) antes de las peticiones que
        // llevan el header Authorization. Ese preflight nunca trae credenciales,
        // asi que hay que dejarlo pasar o el navegador bloquea la peticion.
        if ("OPTIONS".equals(request.getMethod())) {
            return true;
        }

        // El catalogo es publico (GET /api/productos). Todo lo demas pide
        // administrador: las escrituras y cualquier acceso a /api/usuarios.
        boolean escritura = esEscritura(request.getMethod());
        boolean usuarios = request.getRequestURI().startsWith("/api/usuarios");

        if (!escritura && !usuarios) {
            return true;
        }

        Optional<TokenService.Sesion> sesion = tokens.leer(request.getHeader("Authorization"));

        if (sesion.isEmpty()) {
            responder(response, HttpStatus.UNAUTHORIZED, "Necesitas iniciar sesion para hacer esto");
            return false;
        }
        if (sesion.get().rol() != Rol.ADMIN) {
            responder(response, HttpStatus.FORBIDDEN, "Solo un administrador puede hacer esto");
            return false;
        }
        return true;
    }

    private boolean esEscritura(String metodo) {
        return "POST".equals(metodo) || "PUT".equals(metodo) || "DELETE".equals(metodo);
    }

    // Responde con el mismo formato de error que usa el resto de la API:
    // { "status": 401, "mensaje": "...", "campos": {} }
    private void responder(HttpServletResponse response, HttpStatus estado, String mensaje) throws Exception {
        response.setStatus(estado.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(
                "{\"status\":" + estado.value() + ",\"mensaje\":\"" + escapar(mensaje) + "\",\"campos\":{}}");
    }

    private String escapar(String texto) {
        return texto.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
