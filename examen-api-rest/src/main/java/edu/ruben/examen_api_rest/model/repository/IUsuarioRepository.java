package edu.ruben.examen_api_rest.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.ruben.examen_api_rest.model.entity.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario, Long> {

}
