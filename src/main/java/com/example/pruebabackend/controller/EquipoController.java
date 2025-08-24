package com.example.pruebabackend.controller;

import com.example.pruebabackend.model.Equipo;
import com.example.pruebabackend.repository.EquipoRepository;
import com.example.pruebabackend.repository.LigaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {

    private final EquipoRepository equipoRepository;
    private final LigaRepository ligaRepository;

    public EquipoController(EquipoRepository equipoRepository, LigaRepository ligaRepository) {
        this.equipoRepository = equipoRepository;
        this.ligaRepository = ligaRepository;
    }

    // Crear
    @PostMapping
    public ResponseEntity<Equipo> crearEquipo(@RequestBody Equipo equipo) {
        if (equipo.getLiga() != null && equipo.getLiga().getId() != null) {
            var liga = ligaRepository.findById(equipo.getLiga().getId())
                    .orElseThrow(() -> new RuntimeException("Liga no encontrada"));
            equipo.setLiga(liga);
        }
        return ResponseEntity.ok(equipoRepository.save(equipo));
    }

    // Listar todos
    @GetMapping
    public List<Equipo> listarEquipos() {
        return equipoRepository.findAll();
    }

    // Buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<Equipo> obtenerEquipo(@PathVariable Long id) {
        return equipoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por liga (extra requerido en la prueba)
    @GetMapping("/liga/{ligaId}")
    public List<Equipo> buscarPorLiga(@PathVariable Long ligaId) {
        return equipoRepository.findByLigaId(ligaId);
    }

    // Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Equipo> actualizarEquipo(@PathVariable Long id, @RequestBody Equipo equipo) {
        return equipoRepository.findById(id)
                .map(e -> {
                    e.setNombre(equipo.getNombre());
                    e.setCodigo(equipo.getCodigo());
                    if (equipo.getLiga() != null && equipo.getLiga().getId() != null) {
                        var liga = ligaRepository.findById(equipo.getLiga().getId())
                                .orElseThrow(() -> new RuntimeException("Liga no encontrada"));
                        e.setLiga(liga);
                    }
                    return ResponseEntity.ok(equipoRepository.save(e));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminarEquipo(@PathVariable Long id) {
        return equipoRepository.findById(id)
                .map(e -> {
                    equipoRepository.delete(e);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Equipo>> crearOModificarEquipos(@RequestBody List<Equipo> equipos) {
        for (Equipo equipo : equipos) {
            if (equipo.getCodigo() != null &&
                    equipoRepository.findAll().stream().anyMatch(e -> !e.getId().equals(equipo.getId()) &&
                            e.getCodigo().equalsIgnoreCase(equipo.getCodigo()))) {
                throw new RuntimeException("El código del equipo ya existe: " + equipo.getCodigo());
            }
        }
        return ResponseEntity.ok(equipoRepository.saveAll(equipos));
    }

}
