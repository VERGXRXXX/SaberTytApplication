package com.saber.tyt.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.saber.tyt.model.Resultado;

@Repository
public interface ResultadoRepository extends MongoRepository<Resultado, String> {

    List<Resultado> findByEstudianteId(String estudianteId);

    List<Resultado> findByPeriodoAcademico(String periodoAcademico);

    List<Resultado> findByFechaPruebaBetween(LocalDate inicio, LocalDate fin);

    List<Resultado> findByEstudianteIdOrderByFechaPruebaDesc(String estudianteId);

    List<Resultado> findAllByOrderByPuntajeGlobalDesc();

    // Consulta para obtener resultados por rango de puntaje
    List<Resultado> findByPuntajeGlobalGreaterThanEqual(Double puntaje);

    List<Resultado> findByPuntajeGlobalBetween(Double min, Double max);
}