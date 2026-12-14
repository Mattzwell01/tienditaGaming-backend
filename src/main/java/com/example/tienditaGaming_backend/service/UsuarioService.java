package com.example.tienditaGaming_backend.service;

import com.example.tienditaGaming_backend.dto.UsuarioRequest;
import com.example.tienditaGaming_backend.dto.UsuarioResponse;
import com.example.tienditaGaming_backend.error.CorreoDuplicadoException;
import com.example.tienditaGaming_backend.error.RecursoNoEncontradoException;
import com.example.tienditaGaming_backend.model.Rol;
import com.example.tienditaGaming_backend.model.Usuario;
import com.example.tienditaGaming_backend.repository.UsuarioRepository;
import com.example.tienditaGaming_backend.util.HashUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<UsuarioResponse> listar() {
        return repository.findAll().stream().map(this::aRespuesta).toList();
    }

    public UsuarioResponse buscar(Long id) {
        return aRespuesta(repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario " + id)));
    }

    public UsuarioResponse crear(UsuarioRequest solicitud) {
        String correo = solicitud.correo().trim().toLowerCase();
        if (repository.existsByCorreoIgnoreCase(correo)) {
            throw new CorreoDuplicadoException("Ya existe una cuenta con el correo " + correo);
        }
        String salt = HashUtil.nuevoSalt();
        String password = (solicitud.password() == null || solicitud.password().isBlank())
                ? "changeme" : solicitud.password();
        Usuario usuario = new Usuario(
                solicitud.nombre().trim(),
                correo,
                HashUtil.hash(password, salt),
                salt,
                solicitud.telefono() == null ? null : solicitud.telefono().trim(),
                solicitud.region().trim(),
                solicitud.comuna().trim(),
                solicitud.rol() == null ? Rol.CLIENTE : solicitud.rol(),
                LocalDateTime.now());
        return aRespuesta(repository.save(usuario));
    }

    public UsuarioResponse actualizar(Long id, UsuarioRequest solicitud) {
        Usuario actual = repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario " + id));
        String correo = solicitud.correo().trim().toLowerCase();
        boolean cambioDeCorreo = !correo.equalsIgnoreCase(actual.getCorreo());
        if (cambioDeCorreo && repository.existsByCorreoIgnoreCase(correo)) {
            throw new CorreoDuplicadoException("Ya existe una cuenta con el correo " + correo);
        }
        actual.setNombre(solicitud.nombre().trim());
        actual.setCorreo(correo);
        actual.setTelefono(solicitud.telefono() == null ? null : solicitud.telefono().trim());
        actual.setRegion(solicitud.region().trim());
        actual.setComuna(solicitud.comuna().trim());
        if (solicitud.rol() != null) {
            actual.setRol(solicitud.rol());
        }
        if (solicitud.password() != null && !solicitud.password().isBlank()) {
            String salt = HashUtil.nuevoSalt();
            actual.setSalt(salt);
            actual.setPasswordHash(HashUtil.hash(solicitud.password(), salt));
        }
        return aRespuesta(repository.save(actual));
    }

    public void eliminar(Long id) {
        repository.delete(repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario " + id)));
    }

    private UsuarioResponse aRespuesta(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getTelefono(),
                usuario.getRegion(),
                usuario.getComuna(),
                usuario.getRol(),
                usuario.getFechaRegistro());
    }
}
