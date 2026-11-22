package com.example.tienditaGaming_backend.controller;

import com.example.tienditaGaming_backend.dto.PedidoRequest;
import com.example.tienditaGaming_backend.model.Pedido;
import com.example.tienditaGaming_backend.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pedido crear(@Valid @RequestBody PedidoRequest solicitud){
        return service.crear(solicitud);
    }
}
