package com.example.pruebabackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LigaConEquiposDTO {
    private String nombreLiga;
    private String codigoLiga;
    private Long cantidadEquipos;
}
