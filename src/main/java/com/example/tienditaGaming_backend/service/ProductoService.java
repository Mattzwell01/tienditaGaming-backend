package com.example.tienditaGaming_backend.service;

import com.example.tienditaGaming_backend.error.RecursoNoEncontradoException;
import com.example.tienditaGaming_backend.model.Producto;
import com.example.tienditaGaming_backend.repository.ProductoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository){this.repository=repository;}

    public List<Producto> listar(String categoria){
        if(categoria==null||categoria.isBlank()){
            return repository.findAll(Sort.by("id"));
        }
        return repository.findByCategoriaOrderById(categoria);
    }

    public Producto buscar(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el producto "+id));
    }

    public Producto crear(Producto producto){
        producto.setId(null);
        // Si el producto nuevo no trae galeria, su propia imagen hace de miniatura.
        if(producto.getGaleria()==null || producto.getGaleria().isBlank()){
            producto.setGaleria(producto.getImagen());
        }
        return repository.save(producto);
    }

    public Producto actualizar(Long id, Producto datos){
        Producto actual = buscar(id);
        actual.setNombre(datos.getNombre());
        actual.setCategoria(datos.getCategoria());
        actual.setPrecio(datos.getPrecio());
        actual.setStock(datos.getStock());
        actual.setDescripcion(datos.getDescripcion());
        actual.setImagen(datos.getImagen());
        return repository.save(actual);
    }

    public void eliminar(Long id){
        repository.delete(buscar(id));
    }
}
