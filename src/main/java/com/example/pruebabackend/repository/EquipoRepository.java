package com.example.pruebabackend.repository;

import com.example.pruebabackend.model.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EquipoRepository extends JpaRepository<Equipo, Long> {
    List<Equipo> findByLigaId(Long ligaId);
}
