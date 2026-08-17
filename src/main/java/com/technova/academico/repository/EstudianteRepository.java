package com.technova.academico.repository;

import com.technova.academico.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    Optional<Estudiante> findByNumeroIdentificacion(String numeroIdentificacion);
    Optional<Estudiante> findByCodigoEstudiante(String codigoEstudiante);
    boolean existsByCorreo(String correo);
}
