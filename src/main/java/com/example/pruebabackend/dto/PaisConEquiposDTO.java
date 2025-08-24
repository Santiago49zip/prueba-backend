package com.example.pruebabackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaisConEquiposDTO {
    private String nombrePais;
    private String codigoPais;
    private Long cantidadEquipos;
}
