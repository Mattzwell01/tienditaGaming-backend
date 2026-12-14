package com.example.tienditaGaming_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Registra el guard de administrador (ver GuardAdmin).
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final GuardAdmin guardAdmin;

    public WebConfig(GuardAdmin guardAdmin) {
        this.guardAdmin = guardAdmin;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(guardAdmin)
                // En productos y usuarios el guard decide por metodo y por ruta:
                // el GET del catalogo queda publico, el resto pide administrador.
                .addPathPatterns("/api/productos", "/api/productos/**")
                .addPathPatterns("/api/usuarios", "/api/usuarios/**");
    }
}
