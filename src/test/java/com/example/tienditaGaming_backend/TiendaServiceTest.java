package com.example.tienditaGaming_backend;

import com.example.tienditaGaming_backend.dto.ContactoRequest;
import com.example.tienditaGaming_backend.model.Blog;
import com.example.tienditaGaming_backend.model.MensajeContacto;
import com.example.tienditaGaming_backend.service.BlogService;
import com.example.tienditaGaming_backend.service.ContactoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TiendaServiceTest {

    @Autowired
    private BlogService blogService;

    @Autowired
    private ContactoService contactoService;

    @Test
    void hayDosEntradasDeBlogCargadas() {
        List<Blog> blogs = blogService.listar();
        assertEquals(2, blogs.size());
        assertNotNull(blogService.buscar(blogs.get(0).getId()));
    }

    @Test
    void guardaMensajeDeContacto() {
        MensajeContacto mensaje = contactoService.registrar(new ContactoRequest(
                "Pedro Soto", "pedro@duoc.cl", "consulta", "Consulta de prueba para la tienda."));

        assertEquals("pedro@duoc.cl", mensaje.getCorreo());
        assertEquals("Consulta de prueba para la tienda.", mensaje.getMensaje());
    }
}
