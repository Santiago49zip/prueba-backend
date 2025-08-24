package com.example.pruebabackend.controller;

import com.example.pruebabackend.dto.PaisConEquiposDTO;
import com.example.pruebabackend.model.Pais;
import com.example.pruebabackend.repository.PaisRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paises")
public class PaisController {

    private final PaisRepository paisRepository;

    public PaisController(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    // Crear un país (con validación de código único)
    @PostMapping
    public ResponseEntity<?> crearPais(@RequestBody Pais pais) {
        if (pais.getCodigo() != null &&
                paisRepository.findAll().stream().anyMatch(p -> p.getCodigo().equalsIgnoreCase(pais.getCodigo()))) {
            return ResponseEntity.badRequest().body("El código del país ya existe");
        }
        return ResponseEntity.ok(paisRepository.save(pais));
    }

    // Crear o actualizar múltiples países
    @PostMapping("/bulk")
    public ResponseEntity<List<Pais>> crearOModificarPaises(@RequestBody List<Pais> paises) {
        return ResponseEntity.ok(paisRepository.saveAll(paises));
    }

    @GetMapping
    public List<Pais> listarPaises() {
        return paisRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pais> obtenerPais(@PathVariable Long id) {
        return paisRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pais> actualizarPais(@PathVariable Long id, @RequestBody Pais pais) {
        return paisRepository.findById(id)
                .map(p -> {
                    p.setNombre(pais.getNombre());
                    if (pais.getCodigo() != null &&
                            paisRepository.findAll().stream().anyMatch(pa -> !pa.getId().equals(id) && pa.getCodigo().equalsIgnoreCase(pais.getCodigo()))) {
                        throw new RuntimeException("El código del país ya existe");
                    }
                    p.setCodigo(pais.getCodigo());
                    return ResponseEntity.ok(paisRepository.save(p));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminarPais(@PathVariable Long id) {
        return paisRepository.findById(id)
                .map(p -> {
                    paisRepository.delete(p);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/con-equipos")
    public List<PaisConEquiposDTO> cantidadEquiposPorPais() {
        return paisRepository.findAll().stream()
                .map(pais -> new PaisConEquiposDTO(
                        pais.getNombre(),
                        pais.getCodigo(),
                        pais.getLigas().stream()
                                .mapToLong(liga -> liga.getEquipos().size())
                                .sum()
                ))
                .sorted((a, b) -> a.getNombrePais().compareToIgnoreCase(b.getNombrePais()))
                .toList();
    }

}
