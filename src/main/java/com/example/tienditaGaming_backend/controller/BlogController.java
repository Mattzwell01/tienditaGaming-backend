package com.example.tienditaGaming_backend.controller;

import com.example.tienditaGaming_backend.model.Blog;
import com.example.tienditaGaming_backend.service.BlogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    private final BlogService service;

    public BlogController(BlogService service) {
        this.service = service;
    }

    @GetMapping
    public List<Blog> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Blog buscar(@PathVariable Long id) {
        return service.buscar(id);
    }
}
