package com.example.tienditaGaming_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Blog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    // Resumen corto: es lo que se ve en el listado de blogs.
    @Column(nullable = false, length = 300)
    private String descripcionCorta;

    // Texto largo: es lo que se lee en el detalle del blog.
    @Column(nullable = false, length = 4000)
    private String contenido;

    private String imagen;

    @Column(nullable = false)
    private LocalDateTime fecha;

    public Blog() {
    }

    public Blog(String titulo, String descripcionCorta, String contenido, String imagen, LocalDateTime fecha) {
        this.titulo = titulo;
        this.descripcionCorta = descripcionCorta;
        this.contenido = contenido;
        this.imagen = imagen;
        this.fecha = fecha;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcionCorta() {
        return descripcionCorta;
    }

    public void setDescripcionCorta(String descripcionCorta) {
        this.descripcionCorta = descripcionCorta;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}
