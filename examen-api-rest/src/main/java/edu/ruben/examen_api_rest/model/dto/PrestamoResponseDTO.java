package edu.ruben.examen_api_rest.model.dto;

import java.time.LocalDate;

public record PrestamoResponseDTO(
        Long id,
        String nombreUsuario,
        String tituloLibro,
        LocalDate fecha,
        Integer dias) {
}