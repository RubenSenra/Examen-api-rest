package edu.ruben.examen_api_rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ruben.examen_api_rest.model.dto.PrestamoResponseDTO;
import edu.ruben.examen_api_rest.model.repository.IPrestamoRepository;
import jakarta.transaction.Transactional;

@Service
public class PrestamoService {

    @Autowired
    private IPrestamoRepository prestamoRepository;

}
