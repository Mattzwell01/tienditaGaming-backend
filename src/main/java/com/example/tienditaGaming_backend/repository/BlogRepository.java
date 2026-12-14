package com.example.tienditaGaming_backend.repository;

import com.example.tienditaGaming_backend.model.Blog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BlogRepository extends JpaRepository<Blog, Long> {
    List<Blog> findAllByOrderByFechaDesc();
}
