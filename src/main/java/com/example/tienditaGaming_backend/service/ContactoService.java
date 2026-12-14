package com.example.tienditaGaming_backend.service;

import com.example.tienditaGaming_backend.dto.ContactoRequest;
import com.example.tienditaGaming_backend.model.MensajeContacto;
import com.example.tienditaGaming_backend.repository.MensajeContactoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ContactoService {

    private final MensajeContactoRepository repository;

    public ContactoService(MensajeContactoRepository repository) {
        this.repository = repository;
    }

    public MensajeContacto registrar(ContactoRequest solicitud) {
        return repository.save(new MensajeContacto(
                solicitud.nombre().trim(),
                solicitud.correo().trim().toLowerCase(),
                solicitud.asunto().trim(),
                solicitud.mensaje().trim(),
                LocalDateTime.now()));
    }
}
