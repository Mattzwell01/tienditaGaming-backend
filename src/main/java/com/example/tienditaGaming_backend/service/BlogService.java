package com.example.tienditaGaming_backend.service;

import com.example.tienditaGaming_backend.model.Blog;
import com.example.tienditaGaming_backend.error.RecursoNoEncontradoException;
import com.example.tienditaGaming_backend.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {

    private final BlogRepository repository;

    public BlogService(BlogRepository repository) {
        this.repository = repository;
    }

    public List<Blog> listar() {
        return repository.findAllByOrderByFechaDesc();
    }

    public Blog buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la entrada de blog " + id));
    }
}
