package com.technova.academico.repository;

import com.technova.academico.model.Docente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
    Optional<Docente> findByNumeroIdentificacion(String numeroIdentificacion);
    boolean existsByCorreo(String correo);
}
