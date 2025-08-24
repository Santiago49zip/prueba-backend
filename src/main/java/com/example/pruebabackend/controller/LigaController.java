package com.example.pruebabackend.controller;

import com.example.pruebabackend.dto.LigaConEquiposDTO;
import com.example.pruebabackend.model.Liga;
import com.example.pruebabackend.repository.LigaRepository;
import com.example.pruebabackend.repository.PaisRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ligas")
public class LigaController {

    private final LigaRepository ligaRepository;
    private final PaisRepository paisRepository;

    public LigaController(LigaRepository ligaRepository, PaisRepository paisRepository) {
        this.ligaRepository = ligaRepository;
        this.paisRepository = paisRepository;
    }

    // Crear
    @PostMapping
    public ResponseEntity<Liga> crearLiga(@RequestBody Liga liga) {
        if (liga.getPais() != null && liga.getPais().getId() != null) {
            var pais = paisRepository.findById(liga.getPais().getId())
                    .orElseThrow(() -> new RuntimeException("País no encontrado"));
            liga.setPais(pais);
        }
        return ResponseEntity.ok(ligaRepository.save(liga));
    }

    // Listar todos
    @GetMapping
    public List<Liga> listarLigas() {
        return ligaRepository.findAll();
    }

    // Buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<Liga> obtenerLiga(@PathVariable Long id) {
        return ligaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por país (extra requerido en la prueba)
    @GetMapping("/buscar")
    public List<Liga> buscarPorPais(@RequestParam String pais) {
        return ligaRepository.findByPaisNombreContainingIgnoreCase(pais);
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Liga> actualizarLiga(@PathVariable Long id, @RequestBody Liga liga) {
        return ligaRepository.findById(id)
                .map(l -> {
                    l.setNombre(liga.getNombre());
                    l.setCodigo(liga.getCodigo());
                    if (liga.getPais() != null && liga.getPais().getId() != null) {
                        var pais = paisRepository.findById(liga.getPais().getId())
                                .orElseThrow(() -> new RuntimeException("País no encontrado"));
                        l.setPais(pais);
                    }
                    return ResponseEntity.ok(ligaRepository.save(l));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminarLiga(@PathVariable Long id) {
        return ligaRepository.findById(id)
                .map(l -> {
                    ligaRepository.delete(l);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/con-equipos")
    public List<LigaConEquiposDTO> cantidadEquiposPorLiga() {
        return ligaRepository.findAll().stream()
                .map(liga -> new LigaConEquiposDTO(
                        liga.getNombre(),
                        liga.getCodigo(),
                        (long) liga.getEquipos().size()
                ))
                .sorted((a, b) -> b.getCantidadEquipos().compareTo(a.getCantidadEquipos()))
                .toList();
    }

}
