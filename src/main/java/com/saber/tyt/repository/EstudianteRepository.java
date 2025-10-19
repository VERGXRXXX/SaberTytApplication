package com.saber.tyt.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.saber.tyt.model.Estudiante;

@Repository
public interface EstudianteRepository extends MongoRepository<Estudiante, String> {

    Optional<Estudiante> findByNumeroIdentificacion(String numeroIdentificacion);

    Optional<Estudiante> findByUsuarioId(String usuarioId);

    List<Estudiante> findByGrado(String grado);

    List<Estudiante> findByJornada(String jornada);

    List<Estudiante> findByActivo(boolean activo);

    List<Estudiante> findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(
        String nombres, String apellidos);

    boolean existsByNumeroIdentificacion(String numeroIdentificacion);

    boolean existsByEmail(String email);
}