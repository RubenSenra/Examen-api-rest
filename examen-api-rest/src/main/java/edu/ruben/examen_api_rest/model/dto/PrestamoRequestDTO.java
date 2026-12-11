package edu.ruben.examen_api_rest.model.dto;

import java.time.LocalDate;

public record PrestamoRequestDTO(
        Long usuarioId,
        Long libroId,
        LocalDate fecha,
        Integer dias) {
}
