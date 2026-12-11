package edu.ruben.examen_api_rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ruben.examen_api_rest.model.repository.IPrestamoRepository;

@Service
public class PrestamoService {

    @Autowired
    private IPrestamoRepository prestamoRepository;

}
