package com.example.tienditaGaming_backend.controller;

import com.example.tienditaGaming_backend.dto.AuthResponse;
import com.example.tienditaGaming_backend.dto.LoginRequest;
import com.example.tienditaGaming_backend.dto.RegistroRequest;
import com.example.tienditaGaming_backend.dto.SesionResponse;
import com.example.tienditaGaming_backend.error.CredencialesInvalidasException;
import com.example.tienditaGaming_backend.service.AuthService;
import com.example.tienditaGaming_backend.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final TokenService tokens;

    public AuthController(AuthService authService, TokenService tokens) {
        this.authService = authService;
        this.tokens = tokens;
    }

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse registrar(@Valid @RequestBody RegistroRequest solicitud) {
        return authService.registrar(solicitud);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest solicitud) {
        return authService.iniciarSesion(solicitud);
    }

    // Devuelve los datos de la sesion abierta. Si el token no sirve, responde 401.
    @GetMapping("/yo")
    public SesionResponse yo(@RequestHeader(value = "Authorization", required = false) String authorization) {
        TokenService.Sesion sesion = tokens.leer(authorization)
                .orElseThrow(() -> new CredencialesInvalidasException("La sesion no es valida o expiro"));
        return new SesionResponse(sesion.idUsuario(), sesion.nombre(), sesion.correo(), sesion.rol());
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(@RequestHeader(value = "Authorization", required = false) String authorization) {
        tokens.revocar(authorization);
    }
}
