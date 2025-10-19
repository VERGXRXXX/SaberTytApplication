package com.saber.tyt.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.saber.tyt.model.Estudiante;
import com.saber.tyt.model.Resultado;
import com.saber.tyt.repository.ResultadoRepository;

@Service
public class ResultadoService {

    @Autowired
    private ResultadoRepository resultadoRepository;

    @Autowired
    private EstudianteService estudianteService;

    public List<Resultado> obtenerTodos() {
        return resultadoRepository.findAll();
    }

    public Optional<Resultado> obtenerPorId(String id) {
        return resultadoRepository.findById(id);
    }

    public List<Resultado> obtenerPorEstudiante(String estudianteId) {
        return resultadoRepository.findByEstudianteIdOrderByFechaPruebaDesc(estudianteId);
    }

    public List<Resultado> obtenerPorPeriodo(String periodo) {
        return resultadoRepository.findByPeriodoAcademico(periodo);
    }

    /**
     * Crea un nuevo resultado validando los puntajes según el sistema Saber Pro
     */
    public Resultado crearResultado(Resultado resultado) throws IllegalArgumentException {
        // Validar rangos de puntajes (0-300)
        if (!resultado.validarPuntajes()) {
            throw new IllegalArgumentException(
                "Los puntajes deben estar entre 0 y 300 puntos según el sistema Saber Pro"
            );
        }

        // Validar niveles de desempeño (1-4 y A1-B2 para inglés)
        if (!resultado.validarNiveles()) {
            throw new IllegalArgumentException(
                "Los niveles deben estar entre 1 y 4, o A1-B2 para inglés según el sistema Saber Pro"
            );
        }

        // Convertir nivel de inglés a puntaje numérico si está presente
        if (resultado.getNivelIngles() != null) {
            resultado.convertirNivelInglesAPuntaje();
        }

        // Calcular puntajes globales automáticamente
        resultado.calcularPuntajeGlobal();

        // Obtener nombre del estudiante
        Optional<Estudiante> estudiante = estudianteService.obtenerPorId(resultado.getEstudianteId());
        if (estudiante.isPresent()) {
            resultado.setNombreEstudiante(estudiante.get().getNombreCompleto());
        }

        return resultadoRepository.save(resultado);
    }

    /**
     * Actualiza un resultado existente
     */
    public Resultado actualizarResultado(String id, Resultado resultado) throws IllegalArgumentException {
        Optional<Resultado> resultadoExistente = resultadoRepository.findById(id);

        if (!resultadoExistente.isPresent()) {
            return null;
        }

        // Validar antes de actualizar
        if (!resultado.validarPuntajes()) {
            throw new IllegalArgumentException(
                "Los puntajes deben estar entre 0 y 300 puntos según el sistema Saber Pro"
            );
        }

        if (!resultado.validarNiveles()) {
            throw new IllegalArgumentException(
                "Los niveles deben estar entre 1 y 4, o A1-B2 para inglés según el sistema Saber Pro"
            );
        }

        Resultado res = resultadoExistente.get();

        // Actualizar campos
        res.setFechaPrueba(resultado.getFechaPrueba());
        res.setPeriodoAcademico(resultado.getPeriodoAcademico());

        // Competencias Genéricas
        res.setLecturaCritica(resultado.getLecturaCritica());
        res.setRazonamientoCuantitativo(resultado.getRazonamientoCuantitativo());
        res.setCompetenciasCiudadanas(resultado.getCompetenciasCiudadanas());
        res.setComunicacionEscrita(resultado.getComunicacionEscrita());
        res.setNivelIngles(resultado.getNivelIngles());

        // Competencias Específicas
        res.setDisenoSoftware(resultado.getDisenoSoftware());
        res.setFormulacionProyectosIngenieria(resultado.getFormulacionProyectosIngenieria());
        res.setPensamientoCientifico(resultado.getPensamientoCientifico());

        // Niveles
        res.setNivelLecturaCritica(resultado.getNivelLecturaCritica());
        res.setNivelRazonamientoQuantitativo(resultado.getNivelRazonamientoQuantitativo());
        res.setNivelCompetenciasCiudadanas(resultado.getNivelCompetenciasCiudadanas());
        res.setNivelComunicacionEscrita(resultado.getNivelComunicacionEscrita());
        res.setNivelDisenoSoftware(resultado.getNivelDisenoSoftware());
        res.setNivelFormulacionProyectos(resultado.getNivelFormulacionProyectos());
        res.setNivelPensamientoCientifico(resultado.getNivelPensamientoCientifico());

        res.setObservaciones(resultado.getObservaciones());

        // Recalcular puntajes y clasificación
        res.calcularPuntajeGlobal();

        return resultadoRepository.save(res);
    }

    public void eliminarResultado(String id) {
        resultadoRepository.deleteById(id);
    }

    /**
     * Genera estadísticas completas según el sistema Saber Pro
     */
    public Map<String, Object> generarEstadisticas() {
        Map<String, Object> estadisticas = new HashMap<>();
        List<Resultado> resultados = resultadoRepository.findAll();

        if (resultados.isEmpty()) {
            estadisticas.put("totalResultados", 0);
            estadisticas.put("mensaje", "No hay resultados registrados");
            return estadisticas;
        }

        int total = resultados.size();
        estadisticas.put("totalResultados", total);

        // Promedios de Competencias Genéricas
        estadisticas.put("promedioLecturaCritica", calcularPromedio(resultados, r -> r.getLecturaCritica()));
        estadisticas.put("promedioRazonamientoCuantitativo", calcularPromedio(resultados, r -> r.getRazonamientoCuantitativo()));
        estadisticas.put("promedioCompetenciasCiudadanas", calcularPromedio(resultados, r -> r.getCompetenciasCiudadanas()));
        estadisticas.put("promedioComunicacionEscrita", calcularPromedio(resultados, r -> r.getComunicacionEscrita()));
        estadisticas.put("promedioIngles", calcularPromedio(resultados, r -> r.getPuntajeIngles()));

        // Promedios de Competencias Específicas
        estadisticas.put("promedioDisenoSoftware", calcularPromedio(resultados, r -> r.getDisenoSoftware()));
        estadisticas.put("promedioFormulacionProyectos", calcularPromedio(resultados, r -> r.getFormulacionProyectosIngenieria()));
        estadisticas.put("promedioPensamientoCientifico", calcularPromedio(resultados, r -> r.getPensamientoCientifico()));

        // Promedios Globales
        estadisticas.put("promedioGlobalGenerico", calcularPromedio(resultados, r -> r.getPuntajeGlobalGenerico()));
        estadisticas.put("promedioGlobalEspecifico", calcularPromedio(resultados, r -> r.getPuntajeGlobalEspecifico()));
        estadisticas.put("promedioGlobal", calcularPromedio(resultados, r -> r.getPuntajeGlobal()));

        // Distribución por nivel de inglés
        estadisticas.put("distribucionIngles", calcularDistribucionIngles(resultados));

        // Clasificación de desempeño
        estadisticas.put("distribucionDesempeno", calcularDistribucionDesempeno(resultados));

        // Estudiantes elegibles para beneficios
        long elegiblesBecas = resultados.stream()
            .filter(r -> r.getElegibleBecas() != null && r.getElegibleBecas())
            .count();
        long elegiblesICETEX = resultados.stream()
            .filter(r -> r.getElegibleCondonacionICETEX() != null && r.getElegibleCondonacionICETEX())
            .count();

        estadisticas.put("estudiantesElegiblesBecas", elegiblesBecas);
        estadisticas.put("estudiantesElegiblesCondonacionICETEX", elegiblesICETEX);
        estadisticas.put("porcentajeElegiblesBecas", (elegiblesBecas * 100.0) / total);

        // Comparación con promedio nacional (146 puntos según Saber Pro 2024)
        double promedioNacional = 146.0;
        double promedioInstitucional = calcularPromedio(resultados, r -> r.getPuntajeGlobal());
        estadisticas.put("promedioNacionalReferencia", promedioNacional);
        estadisticas.put("diferenciaConPromedioNacional", promedioInstitucional - promedioNacional);

        String desempenoInstitucional;
        if (promedioInstitucional >= 180) {
            desempenoInstitucional = "EXCELENTE - Nivel élite nacional";
        } else if (promedioInstitucional >= 165) {
            desempenoInstitucional = "SOBRESALIENTE - Por encima del promedio";
        } else if (promedioInstitucional >= 145) {
            desempenoInstitucional = "BUENO - En el promedio nacional";
        } else {
            desempenoInstitucional = "DEBE MEJORAR - Por debajo del promedio nacional";
        }
        estadisticas.put("desempenoInstitucional", desempenoInstitucional);

        // Top 10 mejores resultados
        List<Map<String, Object>> top10 = resultados.stream()
            .filter(r -> r.getPuntajeGlobal() != null)
            .sorted((r1, r2) -> r2.getPuntajeGlobal().compareTo(r1.getPuntajeGlobal()))
            .limit(10)
            .map(r -> {
                Map<String, Object> info = new HashMap<>();
                info.put("nombreEstudiante", r.getNombreEstudiante());
                info.put("puntajeGlobal", r.getPuntajeGlobal());
                info.put("clasificacion", r.getClasificacionDesempeno());
                info.put("elegibleBecas", r.getElegibleBecas());
                return info;
            })
            .collect(Collectors.toList());

        estadisticas.put("top10MejoresEstudiantes", top10);

        return estadisticas;
    }

    /**
     * Obtiene los beneficios específicos para un resultado
     */
    public Map<String, Object> obtenerBeneficiosPorResultado(String resultadoId) {
        Map<String, Object> beneficios = new HashMap<>();
        Optional<Resultado> resultadoOpt = resultadoRepository.findById(resultadoId);

        if (!resultadoOpt.isPresent()) {
            beneficios.put("error", "Resultado no encontrado");
            return beneficios;
        }

        Resultado resultado = resultadoOpt.get();
        Double puntaje = resultado.getPuntajeGlobal();

        if (puntaje == null) {
            beneficios.put("error", "El resultado no tiene puntaje global calculado");
            return beneficios;
        }

        List<String> listaBeneficios = new java.util.ArrayList<>();

        // Clasificación general
        beneficios.put("clasificacion", resultado.getClasificacionDesempeno());
        beneficios.put("puntajeGlobal", puntaje);

        // Beneficios según puntaje
        if (puntaje >= 180) {
            listaBeneficios.add("🏆 EXCELENTE - Nivel élite nacional");
            listaBeneficios.add("✅ Elegible para condonación total del crédito ICETEX");
            listaBeneficios.add("✅ Beca del 100% para posgrado en universidades participantes");
            listaBeneficios.add("✅ Reconocimiento en 'La Noche de los Mejores' del Ministerio de Educación");
            listaBeneficios.add("✅ Certificado del Gobierno Nacional");
            listaBeneficios.add("✅ Exención del pago de derechos de grado");
            listaBeneficios.add("✅ Prioridad en becas internacionales");
            beneficios.put("nivelExcelencia", "ÉLITE_NACIONAL");
        } else if (puntaje >= 165) {
            listaBeneficios.add("🌟 SOBRESALIENTE - Muy por encima del promedio");
            listaBeneficios.add("✅ Beca del 30-50% para posgrado");
            listaBeneficios.add("✅ Posible condonación parcial de crédito ICETEX");
            listaBeneficios.add("✅ Descuento del 25-50% en derechos de grado");
            listaBeneficios.add("✅ Reconocimiento institucional");
            beneficios.put("nivelExcelencia", "SOBRESALIENTE");
        } else if (puntaje >= 145) {
            listaBeneficios.add("👍 BUENO - En el promedio nacional");
            listaBeneficios.add("✅ Beca del 10-25% para posgrado");
            listaBeneficios.add("✅ Posible descuento en derechos de grado");
            beneficios.put("nivelExcelencia", "PROMEDIO_NACIONAL");
        } else if (puntaje >= 100) {
            listaBeneficios.add("⚠️ MEDIO - Por debajo del promedio nacional");
            listaBeneficios.add("Recomendación: Fortalecer competencias para próximas oportunidades");
            beneficios.put("nivelExcelencia", "MEDIO");
        } else {
            listaBeneficios.add("⚠️ BAJO - Requiere refuerzo significativo");
            listaBeneficios.add("Recomendación: Cursos de preparación para mejorar competencias");
            beneficios.put("nivelExcelencia", "BAJO");
        }

        beneficios.put("beneficios", listaBeneficios);
        beneficios.put("elegibleBecas", resultado.getElegibleBecas());
        beneficios.put("elegibleCondonacionICETEX", resultado.getElegibleCondonacionICETEX());

        // Recomendaciones específicas
        List<String> recomendaciones = new java.util.ArrayList<>();
        if (puntaje < 165) {
            // Identificar áreas débiles
            if (resultado.getLecturaCritica() != null && resultado.getLecturaCritica() < 145) {
                recomendaciones.add("Mejorar Lectura Crítica: práctica de comprensión textual");
            }
            if (resultado.getRazonamientoCuantitativo() != null && resultado.getRazonamientoCuantitativo() < 145) {
                recomendaciones.add("Mejorar Razonamiento Cuantitativo: reforzar matemáticas");
            }
            if (resultado.getDisenoSoftware() != null && resultado.getDisenoSoftware() < 145) {
                recomendaciones.add("Mejorar Diseño de Software: estudiar patrones y arquitecturas");
            }
        }

        if (!recomendaciones.isEmpty()) {
            beneficios.put("recomendaciones", recomendaciones);
        }

        return beneficios;
    }

    /**
     * Calcula el promedio de un campo específico
     */
    private double calcularPromedio(List<Resultado> resultados, java.util.function.Function<Resultado, Double> extractor) {
        return resultados.stream()
            .map(extractor)
            .filter(valor -> valor != null && valor > 0)
            .mapToDouble(Double::doubleValue)
            .average()
            .orElse(0.0);
    }

    /**
     * Calcula la distribución de niveles de inglés
     */
    private Map<String, Long> calcularDistribucionIngles(List<Resultado> resultados) {
        Map<String, Long> distribucion = new HashMap<>();

        distribucion.put("A1", resultados.stream().filter(r -> "A1".equalsIgnoreCase(r.getNivelIngles()) || "A-".equalsIgnoreCase(r.getNivelIngles())).count());
        distribucion.put("A2", resultados.stream().filter(r -> "A2".equalsIgnoreCase(r.getNivelIngles())).count());
        distribucion.put("B1", resultados.stream().filter(r -> "B1".equalsIgnoreCase(r.getNivelIngles())).count());
        distribucion.put("B2", resultados.stream().filter(r -> "B2".equalsIgnoreCase(r.getNivelIngles()) || "B+".equalsIgnoreCase(r.getNivelIngles())).count());

        return distribucion;
    }

    /**
     * Calcula la distribución por clasificación de desempeño
     */
    private Map<String, Long> calcularDistribucionDesempeno(List<Resultado> resultados) {
        Map<String, Long> distribucion = new HashMap<>();

        distribucion.put("BAJO", resultados.stream().filter(r -> "BAJO".equals(r.getClasificacionDesempeno())).count());
        distribucion.put("MEDIO", resultados.stream().filter(r -> "MEDIO".equals(r.getClasificacionDesempeno())).count());
        distribucion.put("BUENO", resultados.stream().filter(r -> "BUENO".equals(r.getClasificacionDesempeno())).count());
        distribucion.put("SOBRESALIENTE", resultados.stream().filter(r -> "SOBRESALIENTE".equals(r.getClasificacionDesempeno())).count());
        distribucion.put("EXCELENTE", resultados.stream().filter(r -> "EXCELENTE".equals(r.getClasificacionDesempeno())).count());

        return distribucion;
    }
}