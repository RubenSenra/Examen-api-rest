package edu.ruben.examen_api_rest.service.Imple;

import java.util.List;

import edu.ruben.examen_api_rest.model.dto.PrestamoResponseDTO;

public interface IPrestamoServiceImpl {

    List<PrestamoResponseDTO> leerPrestamos();
}
