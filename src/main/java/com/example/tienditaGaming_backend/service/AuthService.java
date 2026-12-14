package com.example.tienditaGaming_backend.service;

import com.example.tienditaGaming_backend.dto.AuthResponse;
import com.example.tienditaGaming_backend.dto.LoginRequest;
import com.example.tienditaGaming_backend.dto.RegistroRequest;
import com.example.tienditaGaming_backend.error.CorreoDuplicadoException;
import com.example.tienditaGaming_backend.error.CredencialesInvalidasException;
import com.example.tienditaGaming_backend.model.Rol;
import com.example.tienditaGaming_backend.model.Usuario;
import com.example.tienditaGaming_backend.repository.UsuarioRepository;
import com.example.tienditaGaming_backend.util.HashUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {

    private final UsuarioRepository usuarios;
    private final TokenService tokens;

    public AuthService(UsuarioRepository usuarios, TokenService tokens) {
        this.usuarios = usuarios;
        this.tokens = tokens;
    }

    public AuthResponse registrar(RegistroRequest solicitud) {
        String correo = solicitud.correo().trim().toLowerCase();
        if (usuarios.existsByCorreoIgnoreCase(correo)) {
            throw new CorreoDuplicadoException("Ya existe una cuenta con el correo " + correo);
        }
        String salt = HashUtil.nuevoSalt();
        Usuario usuario = new Usuario(
                solicitud.nombre().trim(),
                correo,
                HashUtil.hash(solicitud.password(), salt),
                salt,
                solicitud.telefono() == null ? null : solicitud.telefono().trim(),
                solicitud.region().trim(),
                solicitud.comuna().trim(),
                Rol.CLIENTE,
                LocalDateTime.now());
        usuario = usuarios.save(usuario);
        return responder(usuario);
    }

    public AuthResponse iniciarSesion(LoginRequest solicitud) {
        Usuario usuario = usuarios.findByCorreoIgnoreCase(solicitud.correo().trim())
                .orElseThrow(() -> new CredencialesInvalidasException("El correo o la contraseña no son correctos"));
        if (!HashUtil.coincide(solicitud.password(), usuario.getSalt(), usuario.getPasswordHash())) {
            throw new CredencialesInvalidasException("El correo o la contraseña no son correctos");
        }
        return responder(usuario);
    }

    private AuthResponse responder(Usuario usuario) {
        String token = tokens.emitir(usuario.getId(), usuario.getNombre(), usuario.getCorreo(), usuario.getRol());
        return new AuthResponse(token, usuario.getId(), usuario.getNombre(), usuario.getCorreo(), usuario.getRol());
    }
}
