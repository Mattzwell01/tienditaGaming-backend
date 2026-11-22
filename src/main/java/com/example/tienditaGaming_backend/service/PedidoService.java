package com.example.tienditaGaming_backend.service;

import com.example.tienditaGaming_backend.dto.LineaPedido;
import com.example.tienditaGaming_backend.dto.PedidoRequest;
import com.example.tienditaGaming_backend.error.RecursoNoEncontradoException;
import com.example.tienditaGaming_backend.error.StockInsuficienteException;
import com.example.tienditaGaming_backend.model.Pedido;
import com.example.tienditaGaming_backend.model.Producto;
import com.example.tienditaGaming_backend.repository.PedidoRepository;
import com.example.tienditaGaming_backend.repository.ProductoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PedidoService {
    private final ProductoRepository productos;
    private final PedidoRepository pedidos;

    public PedidoService(ProductoRepository productos, PedidoRepository pedidos) {
        this.productos = productos;
        this.pedidos = pedidos;
    }

    @Transactional
    public Pedido crear(@Valid PedidoRequest solicitud){
        int unidades =0;
        int total=0;

        for(LineaPedido linea : solicitud.lineas()){
            Producto producto = productos.findById(linea.productoId())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "No existe el producto "+ linea.productoId()
            ));

            if (producto.getStock() < linea.cantidad()){
                throw new StockInsuficienteException("No hay stock suficiente de <<"+producto.getNombre()
                +">>: quedan "+producto.getStock()+" unidades");
            }
            producto.setStock(producto.getStock() - linea.cantidad());
            unidades+= linea.cantidad();
            total+=producto.getPrecio()* linea.cantidad();
        }
        return pedidos.save(new Pedido(LocalDateTime.now(), unidades, total));
    }
}
