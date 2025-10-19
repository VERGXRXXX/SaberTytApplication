package com.saber.tyt.dto;

import java.time.LocalDate;

/**
 * DTO para transferir información de resultados Saber Pro
 * Actualizado con competencias reales de Ingeniería de Sistemas
 */
public class ResultadoDTO {

    private String id;
    private String estudianteId;
    private String nombreEstudiante;
    private LocalDate fechaPrueba;
    private String periodoAcademico;

    // ===== COMPETENCIAS GENÉRICAS (Obligatorias) =====

    private Double lecturaCritica;              // 35 preguntas, 0-300 puntos
    private Double razonamientoCuantitativo;    // 35 preguntas, 0-300 puntos
    private Double competenciasCiudadanas;      // 35 preguntas, 0-300 puntos
    private Double comunicacionEscrita;         // Texto escrito, 0-300 puntos

    private String nivelIngles;                 // A1, A2, B1, B2
    private Double puntajeIngles;               // 55 preguntas, convertido a 0-300

    // ===== COMPETENCIAS ESPECÍFICAS (Ingeniería de Sistemas) =====

    private Double disenoSoftware;                    // 0-300 puntos
    private Double formulacionProyectosIngenieria;    // 0-300 puntos
    private Double pensamientoCientifico;             // 0-300 puntos

    // ===== PUNTAJES GLOBALES =====

    private Double puntajeGlobalGenerico;
    private Double puntajeGlobalEspecifico;
    private Double puntajeGlobal;

    // ===== NIVELES DE DESEMPEÑO =====
    // Escala: 1 a 4 (4 = más alto)

    private Integer nivelLecturaCritica;
    private Integer nivelRazonamientoQuantitativo;
    private Integer nivelCompetenciasCiudadanas;
    private Integer nivelComunicacionEscrita;
    // nivelIngles ya está como String (A1-B2)

    private Integer nivelDisenoSoftware;
    private Integer nivelFormulacionProyectos;
    private Integer nivelPensamientoCientifico;

    // ===== CLASIFICACIÓN Y BENEFICIOS =====

    private String clasificacionDesempeno;      // BAJO, MEDIO, BUENO, SOBRESALIENTE, EXCELENTE
    private Boolean elegibleBecas;
    private Boolean elegibleCondonacionICETEX;

    private String observaciones;

    // Constructores
    public ResultadoDTO() {
    }

    // ===== GETTERS Y SETTERS =====

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(String estudianteId) {
        this.estudianteId = estudianteId;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public void setNombreEstudiante(String nombreEstudiante) {
        this.nombreEstudiante = nombreEstudiante;
    }

    public LocalDate getFechaPrueba() {
        return fechaPrueba;
    }

    public void setFechaPrueba(LocalDate fechaPrueba) {
        this.fechaPrueba = fechaPrueba;
    }

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public Double getLecturaCritica() {
        return lecturaCritica;
    }

    public void setLecturaCritica(Double lecturaCritica) {
        this.lecturaCritica = lecturaCritica;
    }

    public Double getRazonamientoCuantitativo() {
        return razonamientoCuantitativo;
    }

    public void setRazonamientoCuantitativo(Double razonamientoCuantitativo) {
        this.razonamientoCuantitativo = razonamientoCuantitativo;
    }

    public Double getCompetenciasCiudadanas() {
        return competenciasCiudadanas;
    }

    public void setCompetenciasCiudadanas(Double competenciasCiudadanas) {
        this.competenciasCiudadanas = competenciasCiudadanas;
    }

    public Double getComunicacionEscrita() {
        return comunicacionEscrita;
    }

    public void setComunicacionEscrita(Double comunicacionEscrita) {
        this.comunicacionEscrita = comunicacionEscrita;
    }

    public String getNivelIngles() {
        return nivelIngles;
    }

    public void setNivelIngles(String nivelIngles) {
        this.nivelIngles = nivelIngles;
    }

    public Double getPuntajeIngles() {
        return puntajeIngles;
    }

    public void setPuntajeIngles(Double puntajeIngles) {
        this.puntajeIngles = puntajeIngles;
    }

    public Double getDisenoSoftware() {
        return disenoSoftware;
    }

    public void setDisenoSoftware(Double disenoSoftware) {
        this.disenoSoftware = disenoSoftware;
    }

    public Double getFormulacionProyectosIngenieria() {
        return formulacionProyectosIngenieria;
    }

    public void setFormulacionProyectosIngenieria(Double formulacionProyectosIngenieria) {
        this.formulacionProyectosIngenieria = formulacionProyectosIngenieria;
    }

    public Double getPensamientoCientifico() {
        return pensamientoCientifico;
    }

    public void setPensamientoCientifico(Double pensamientoCientifico) {
        this.pensamientoCientifico = pensamientoCientifico;
    }

    public Double getPuntajeGlobalGenerico() {
        return puntajeGlobalGenerico;
    }

    public void setPuntajeGlobalGenerico(Double puntajeGlobalGenerico) {
        this.puntajeGlobalGenerico = puntajeGlobalGenerico;
    }

    public Double getPuntajeGlobalEspecifico() {
        return puntajeGlobalEspecifico;
    }

    public void setPuntajeGlobalEspecifico(Double puntajeGlobalEspecifico) {
        this.puntajeGlobalEspecifico = puntajeGlobalEspecifico;
    }

    public Double getPuntajeGlobal() {
        return puntajeGlobal;
    }

    public void setPuntajeGlobal(Double puntajeGlobal) {
        this.puntajeGlobal = puntajeGlobal;
    }

    public Integer getNivelLecturaCritica() {
        return nivelLecturaCritica;
    }

    public void setNivelLecturaCritica(Integer nivelLecturaCritica) {
        this.nivelLecturaCritica = nivelLecturaCritica;
    }

    public Integer getNivelRazonamientoQuantitativo() {
        return nivelRazonamientoQuantitativo;
    }

    public void setNivelRazonamientoQuantitativo(Integer nivelRazonamientoQuantitativo) {
        this.nivelRazonamientoQuantitativo = nivelRazonamientoQuantitativo;
    }

    public Integer getNivelCompetenciasCiudadanas() {
        return nivelCompetenciasCiudadanas;
    }

    public void setNivelCompetenciasCiudadanas(Integer nivelCompetenciasCiudadanas) {
        this.nivelCompetenciasCiudadanas = nivelCompetenciasCiudadanas;
    }

    public Integer getNivelComunicacionEscrita() {
        return nivelComunicacionEscrita;
    }

    public void setNivelComunicacionEscrita(Integer nivelComunicacionEscrita) {
        this.nivelComunicacionEscrita = nivelComunicacionEscrita;
    }

    public Integer getNivelDisenoSoftware() {
        return nivelDisenoSoftware;
    }

    public void setNivelDisenoSoftware(Integer nivelDisenoSoftware) {
        this.nivelDisenoSoftware = nivelDisenoSoftware;
    }

    public Integer getNivelFormulacionProyectos() {
        return nivelFormulacionProyectos;
    }

    public void setNivelFormulacionProyectos(Integer nivelFormulacionProyectos) {
        this.nivelFormulacionProyectos = nivelFormulacionProyectos;
    }

    public Integer getNivelPensamientoCientifico() {
        return nivelPensamientoCientifico;
    }

    public void setNivelPensamientoCientifico(Integer nivelPensamientoCientifico) {
        this.nivelPensamientoCientifico = nivelPensamientoCientifico;
    }

    public String getClasificacionDesempeno() {
        return clasificacionDesempeno;
    }

    public void setClasificacionDesempeno(String clasificacionDesempeno) {
        this.clasificacionDesempeno = clasificacionDesempeno;
    }

    public Boolean getElegibleBecas() {
        return elegibleBecas;
    }

    public void setElegibleBecas(Boolean elegibleBecas) {
        this.elegibleBecas = elegibleBecas;
    }

    public Boolean getElegibleCondonacionICETEX() {
        return elegibleCondonacionICETEX;
    }

    public void setElegibleCondonacionICETEX(Boolean elegibleCondonacionICETEX) {
        this.elegibleCondonacionICETEX = elegibleCondonacionICETEX;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}