package com.example.tienditaGaming_backend.controller;

import com.example.tienditaGaming_backend.dto.ContactoRequest;
import com.example.tienditaGaming_backend.model.MensajeContacto;
import com.example.tienditaGaming_backend.service.ContactoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contacto")
public class ContactoController {

    private final ContactoService service;

    public ContactoController(ContactoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MensajeContacto enviar(@Valid @RequestBody ContactoRequest solicitud) {
        return service.registrar(solicitud);
    }
}
