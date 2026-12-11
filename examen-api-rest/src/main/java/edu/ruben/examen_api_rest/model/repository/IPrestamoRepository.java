package edu.ruben.examen_api_rest.model.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ruben.examen_api_rest.model.entity.Prestamo;

public interface IPrestamoRepository extends JpaRepository<Prestamo, Long> {

    // List<Prestamo> findById(long id);
}
