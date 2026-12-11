package edu.ruben.examen_api_rest.service;

import edu.ruben.examen_api_rest.controller.PrestamoController;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.ruben.examen_api_rest.model.dto.PrestamoResponseDTO;
import edu.ruben.examen_api_rest.model.entity.Prestamo;
import edu.ruben.examen_api_rest.model.repository.IPrestamoRepository;
import edu.ruben.examen_api_rest.service.Imple.IPrestamoServiceImpl;
import jakarta.transaction.Transactional;

@Service
public class PrestamoService implements IPrestamoServiceImpl {

    private final PrestamoController prestamoController;
    @Autowired
    private IPrestamoRepository prestamoRepository;

    PrestamoService(PrestamoController prestamoController) {
        this.prestamoController = prestamoController;
    }

    @Override
    @Transactional
    public List<PrestamoResponseDTO> leerPrestamos() {

        List<Prestamo> listaPrestamos = prestamoRepository.findAll();

        List<PrestamoResponseDTO> pRDTO = new ArrayList<>();

        for (Prestamo p : listaPrestamos) {
            pRDTO.add(new PrestamoResponseDTO(p.getId(), p.getUsuario(), p.getLibro(), p.getFecha(), p.getDias()));
        }

        return null;

    }

}
