package com.saber.tyt.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "resultados")
public class Resultado {

    @Id
    private String id;

    @Indexed
    private String estudianteId;

    private String nombreEstudiante;

    private LocalDate fechaPrueba;

    private String periodoAcademico;

    // ===== COMPETENCIAS GENÉRICAS (Obligatorias) =====
    // Escala: 0-300 puntos cada una

    private Double lecturaCritica;          // 35 preguntas
    private Double razonamientoCuantitativo; // 35 preguntas
    private Double competenciasCiudadanas;   // 35 preguntas
    private Double comunicacionEscrita;      // Texto escrito

    // Inglés usa escala diferente: A1, A2, B1, B2
    private String nivelIngles;              // A1, A2, B1, B2
    private Double puntajeIngles;            // 55 preguntas, convertido a escala 0-300

    // ===== COMPETENCIAS ESPECÍFICAS (Ingeniería de Sistemas) =====
    // Escala: 0-300 puntos cada una

    private Double disenoSoftware;                    // Módulo específico 1
    private Double formulacionProyectosIngenieria;    // Módulo específico 2
    private Double pensamientoCientifico;             // Módulo específico 3

    // ===== PUNTAJES CALCULADOS =====

    private Double puntajeGlobalGenerico;    // Promedio de competencias genéricas
    private Double puntajeGlobalEspecifico;  // Promedio de competencias específicas
    private Double puntajeGlobal;            // Promedio total

    // ===== NIVELES DE DESEMPEÑO =====
    // Escala cualitativa: 1 a 4 (4 = más alto)

    private Integer nivelLecturaCritica;
    private Integer nivelRazonamientoQuantitativo;
    private Integer nivelCompetenciasCiudadanas;
    private Integer nivelComunicacionEscrita;
    // nivelIngles ya está definido como String (A1-B2)

    private Integer nivelDisenoSoftware;
    private Integer nivelFormulacionProyectos;
    private Integer nivelPensamientoCientifico;

    // ===== CLASIFICACIÓN Y BENEFICIOS =====

    private String clasificacionDesempeno;   // BAJO, MEDIO, BUENO, SOBRESALIENTE, EXCELENTE
    private Boolean elegibleBecas;           // Si está en el 10% superior
    private Boolean elegibleCondonacionICETEX; // Si está en los mejores a nivel nacional

    private String observaciones;
    private LocalDate fechaRegistro;

    // Constructores
    public Resultado() {
        this.fechaRegistro = LocalDate.now();
        this.elegibleBecas = false;
        this.elegibleCondonacionICETEX = false;
    }

    // ===== MÉTODOS DE CÁLCULO =====

    /**
     * Calcula el puntaje global de competencias genéricas
     * Incluye: Lectura Crítica, Razonamiento Cuantitativo, Competencias Ciudadanas,
     * Comunicación Escrita e Inglés
     */
    public void calcularPuntajeGlobalGenerico() {
        int conteo = 0;
        double suma = 0;

        if (lecturaCritica != null) { suma += lecturaCritica; conteo++; }
        if (razonamientoCuantitativo != null) { suma += razonamientoCuantitativo; conteo++; }
        if (competenciasCiudadanas != null) { suma += competenciasCiudadanas; conteo++; }
        if (comunicacionEscrita != null) { suma += comunicacionEscrita; conteo++; }
        if (puntajeIngles != null) { suma += puntajeIngles; conteo++; }

        this.puntajeGlobalGenerico = conteo > 0 ? suma / conteo : 0.0;
    }

    /**
     * Calcula el puntaje global de competencias específicas
     * Para Ingeniería de Sistemas: Diseño Software, Proyectos, Pensamiento Científico
     */
    public void calcularPuntajeGlobalEspecifico() {
        int conteo = 0;
        double suma = 0;

        if (disenoSoftware != null) { suma += disenoSoftware; conteo++; }
        if (formulacionProyectosIngenieria != null) { suma += formulacionProyectosIngenieria; conteo++; }
        if (pensamientoCientifico != null) { suma += pensamientoCientifico; conteo++; }

        this.puntajeGlobalEspecifico = conteo > 0 ? suma / conteo : 0.0;
    }

    /**
     * Calcula el puntaje global final (promedio de todas las competencias)
     */
    public void calcularPuntajeGlobal() {
        calcularPuntajeGlobalGenerico();
        calcularPuntajeGlobalEspecifico();

        int conteo = 0;
        double suma = 0;

        if (puntajeGlobalGenerico != null && puntajeGlobalGenerico > 0) {
            suma += puntajeGlobalGenerico;
            conteo++;
        }
        if (puntajeGlobalEspecifico != null && puntajeGlobalEspecifico > 0) {
            suma += puntajeGlobalEspecifico;
            conteo++;
        }

        this.puntajeGlobal = conteo > 0 ? suma / conteo : 0.0;

        // Calcular clasificación y elegibilidad
        clasificarDesempeno();
    }

    /**
     * Clasifica el desempeño según rangos del Saber Pro
     * Promedio nacional: 145-151
     * Bueno: 145-149
     * Sobresaliente: 165-180
     * Excelente: 180+
     */
    private void clasificarDesempeno() {
        if (this.puntajeGlobal == null) {
            this.clasificacionDesempeno = "SIN_CLASIFICAR";
            return;
        }

        if (this.puntajeGlobal < 100) {
            this.clasificacionDesempeno = "BAJO";
        } else if (this.puntajeGlobal < 145) {
            this.clasificacionDesempeno = "MEDIO";
        } else if (this.puntajeGlobal < 165) {
            this.clasificacionDesempeno = "BUENO";
        } else if (this.puntajeGlobal < 180) {
            this.clasificacionDesempeno = "SOBRESALIENTE";
            this.elegibleBecas = true;
        } else {
            this.clasificacionDesempeno = "EXCELENTE";
            this.elegibleBecas = true;
            this.elegibleCondonacionICETEX = true;
        }
    }

    /**
     * Convierte nivel de inglés (A1-B2) a puntaje numérico para cálculos
     */
    public void convertirNivelInglesAPuntaje() {
        if (this.nivelIngles == null) {
            this.puntajeIngles = null;
            return;
        }

        switch (this.nivelIngles.toUpperCase()) {
            case "A-":
            case "A1":
                this.puntajeIngles = 100.0;
                break;
            case "A2":
                this.puntajeIngles = 150.0;
                break;
            case "B1":
                this.puntajeIngles = 200.0;
                break;
            case "B+":
            case "B2":
                this.puntajeIngles = 250.0;
                break;
            default:
                this.puntajeIngles = 0.0;
        }
    }

    /**
     * Valida que los puntajes estén en el rango correcto (0-300)
     */
    public boolean validarPuntajes() {
        return validarPuntaje(lecturaCritica) &&
               validarPuntaje(razonamientoCuantitativo) &&
               validarPuntaje(competenciasCiudadanas) &&
               validarPuntaje(comunicacionEscrita) &&
               validarPuntaje(puntajeIngles) &&
               validarPuntaje(disenoSoftware) &&
               validarPuntaje(formulacionProyectosIngenieria) &&
               validarPuntaje(pensamientoCientifico);
    }

    private boolean validarPuntaje(Double puntaje) {
        return puntaje == null || (puntaje >= 0 && puntaje <= 300);
    }

    /**
     * Valida que los niveles estén en el rango correcto (1-4)
     */
    public boolean validarNiveles() {
        return validarNivel(nivelLecturaCritica) &&
               validarNivel(nivelRazonamientoQuantitativo) &&
               validarNivel(nivelCompetenciasCiudadanas) &&
               validarNivel(nivelComunicacionEscrita) &&
               validarNivel(nivelDisenoSoftware) &&
               validarNivel(nivelFormulacionProyectos) &&
               validarNivel(nivelPensamientoCientifico) &&
               validarNivelIngles();
    }

    private boolean validarNivel(Integer nivel) {
        return nivel == null || (nivel >= 1 && nivel <= 4);
    }

    private boolean validarNivelIngles() {
        if (nivelIngles == null) {
			return true;
		}
        String nivel = nivelIngles.toUpperCase();
        return nivel.equals("A-") || nivel.equals("A1") ||
               nivel.equals("A2") || nivel.equals("B1") ||
               nivel.equals("B+") || nivel.equals("B2");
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

    public void setRazonamientoCuantitativo(Double razonamientoQuantitativo) {
        this.razonamientoCuantitativo = razonamientoQuantitativo;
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
        convertirNivelInglesAPuntaje();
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

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}