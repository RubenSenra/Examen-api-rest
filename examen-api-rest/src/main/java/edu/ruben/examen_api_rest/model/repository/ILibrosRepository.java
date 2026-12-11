package edu.ruben.examen_api_rest.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ruben.examen_api_rest.model.entity.Libro;

public interface ILibrosRepository extends JpaRepository<Libro, Long> {

}
