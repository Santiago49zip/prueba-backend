package com.example.pruebabackend.repository;

import com.example.pruebabackend.model.Liga;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LigaRepository extends JpaRepository<Liga, Long> {
    List<Liga> findByPaisNombreContainingIgnoreCase(String nombre);
}
