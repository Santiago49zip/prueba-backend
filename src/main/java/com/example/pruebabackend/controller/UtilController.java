package com.example.pruebabackend.controller;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

@RestController
@RequestMapping("/api/util")
public class UtilController {

    // 1️⃣ Verificar anagramas
    @GetMapping("/anagramas")
    public boolean sonAnagramas(@RequestParam String str1, @RequestParam String str2) {
        char[] arr1 = str1.toLowerCase().toCharArray();
        char[] arr2 = str2.toLowerCase().toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }

    // 2️⃣ Número par o impar (máx 4 dígitos)
    @GetMapping("/par-impar")
    public String parOImpar(@RequestParam int num) {
        if (String.valueOf(num).length() > 4) {
            return "Error: el número tiene más de 4 dígitos";
        }
        return (num % 2 == 0) ? "Par" : "Impar";
    }

    // 3️⃣ Moneda más pesada (con 2 comparaciones reales)
    @GetMapping("/moneda-pesada")
    public String monedaPesada(@RequestParam int pesadaIndex) {
        // monedas M1..M9 representadas por índices (1-9)
        // pesadaIndex indica cuál es la moneda más pesada (ejemplo: 9 significa M9)
        int[] pesos = new int[9];
        Arrays.fill(pesos, 10); // todas pesan 10
        pesos[pesadaIndex - 1] = 11; // la falsa pesa más

        int pesoGrupo1 = pesos[0] + pesos[1] + pesos[2];
        int pesoGrupo2 = pesos[3] + pesos[4] + pesos[5];

        int[] sospechosos;
        if (pesoGrupo1 == pesoGrupo2) {
            // está en M7,M8,M9
            sospechosos = new int[]{6, 7, 8}; // índices base 0
        } else if (pesoGrupo1 > pesoGrupo2) {
            sospechosos = new int[]{0, 1, 2};
        } else {
            sospechosos = new int[]{3, 4, 5};
        }

        // Segunda comparación: sospechoso[0] vs sospechoso[1]
        if (pesos[sospechosos[0]] > pesos[sospechosos[1]]) {
            return "La moneda más pesada es M" + (sospechosos[0] + 1);
        } else if (pesos[sospechosos[0]] < pesos[sospechosos[1]]) {
            return "La moneda más pesada es M" + (sospechosos[1] + 1);
        } else {
            return "La moneda más pesada es M" + (sospechosos[2] + 1);
        }
    }


    // 4️⃣ Verificar palíndromo
    @GetMapping("/palindromo")
    public boolean esPalindromo(@RequestParam String texto) {
        String limpio = texto.replaceAll("\\s+", "").toLowerCase();
        return new StringBuilder(limpio).reverse().toString().equals(limpio);
    }

    // 5️⃣ Fecha: sumar 2 años y 3 meses, calcular diferencia en años con la actual
    @GetMapping("/fecha")
    public String procesarFecha(@RequestParam String fecha) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fechaNacimiento = LocalDate.parse(fecha, formatter);

        // Sumar 2 años y 3 meses
        LocalDate fechaModificada = fechaNacimiento.plusYears(2).plusMonths(3);

        // Calcular diferencia en años con la fecha actual
        LocalDate hoy = LocalDate.now();
        int diffAnios = Period.between(fechaModificada, hoy).getYears();

        return "Fecha modificada: " + fechaModificada.format(formatter) +
                ", diferencia en años con hoy: " + diffAnios;
    }
}
