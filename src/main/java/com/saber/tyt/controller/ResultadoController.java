package com.saber.tyt.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saber.tyt.model.Resultado;
import com.saber.tyt.service.ResultadoService;

@RestController
@RequestMapping("/api/resultados")
public class ResultadoController {

    @Autowired
    private ResultadoService resultadoService;

    /**
     * Lista todos los resultados
     */
    @GetMapping
    public ResponseEntity<List<Resultado>> listarResultados() {
        List<Resultado> resultados = resultadoService.obtenerTodos();
        return ResponseEntity.ok(resultados);
    }

    /**
     * Obtiene un resultado específico por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Resultado> obtenerResultado(@PathVariable String id) {
        Optional<Resultado> resultado = resultadoService.obtenerPorId(id);
        return resultado.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Obtiene todos los resultados de un estudiante
     */
    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<Resultado>> obtenerResultadosPorEstudiante(@PathVariable String estudianteId) {
        List<Resultado> resultados = resultadoService.obtenerPorEstudiante(estudianteId);
        return ResponseEntity.ok(resultados);
    }

    /**
     * Obtiene resultados por período académico
     */
    @GetMapping("/periodo/{periodo}")
    public ResponseEntity<List<Resultado>> obtenerResultadosPorPeriodo(@PathVariable String periodo) {
        List<Resultado> resultados = resultadoService.obtenerPorPeriodo(periodo);
        return ResponseEntity.ok(resultados);
    }

    /**
     * Crea un nuevo resultado con validaciones del sistema Saber Pro
     */
    @PostMapping
    public ResponseEntity<?> crearResultado(@RequestBody Resultado resultado) {
        try {
            // El servicio valida automáticamente según rangos Saber Pro (0-300)
            // y niveles de desempeño (1-4 o A1-B2 para inglés)
            Resultado nuevoResultado = resultadoService.crearResultado(resultado);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoResultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                    "error", "Validación fallida",
                    "mensaje", e.getMessage(),
                    "ayuda", "Los puntajes deben estar entre 0-300. Los niveles entre 1-4 (o A1-B2 para inglés)"
                ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                    "error", "Error al crear resultado",
                    "mensaje", e.getMessage()
                ));
        }
    }

    /**
     * Actualiza un resultado existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarResultado(@PathVariable String id,
                                                @RequestBody Resultado resultado) {
        try {
            Resultado resultadoActualizado = resultadoService.actualizarResultado(id, resultado);
            if (resultadoActualizado != null) {
                return ResponseEntity.ok(resultadoActualizado);
            }
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                    "error", "Validación fallida",
                    "mensaje", e.getMessage()
                ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                    "error", "Error al actualizar resultado",
                    "mensaje", e.getMessage()
                ));
        }
    }

    /**
     * Elimina un resultado
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarResultado(@PathVariable String id) {
        try {
            resultadoService.eliminarResultado(id);
            return ResponseEntity.ok().body(Map.of(
                "mensaje", "Resultado eliminado correctamente"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                    "error", "Error al eliminar resultado",
                    "mensaje", e.getMessage()
                ));
        }
    }

    /**
     * Obtiene los beneficios específicos que puede recibir un estudiante
     * basado en su puntaje en el Saber Pro
     *
     * Incluye:
     * - Clasificación del desempeño
     * - Elegibilidad para becas
     * - Elegibilidad para condonación ICETEX
     * - Lista detallada de beneficios disponibles
     * - Recomendaciones de mejora
     */
    @GetMapping("/{id}/beneficios")
    public ResponseEntity<?> obtenerBeneficios(@PathVariable String id) {
        try {
            Map<String, Object> beneficios = resultadoService.obtenerBeneficiosPorResultado(id);

            if (beneficios.containsKey("error")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(beneficios);
            }

            return ResponseEntity.ok(beneficios);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                    "error", "Error al obtener beneficios",
                    "mensaje", e.getMessage()
                ));
        }
    }

    /**
     * Obtiene estadísticas generales del sistema Saber Pro
     *
     * Incluye:
     * - Promedios por competencia genérica y específica
     * - Distribución de niveles de inglés
     * - Distribución por clasificación de desempeño
     * - Comparación con promedio nacional (146 puntos)
     * - Cantidad de estudiantes elegibles para beneficios
     * - Top 10 mejores estudiantes
     */
    @GetMapping("/estadisticas/generales")
    public ResponseEntity<Map<String, Object>> obtenerEstadisticasGenerales() {
        Map<String, Object> estadisticas = resultadoService.generarEstadisticas();
        return ResponseEntity.ok(estadisticas);
    }

    /**
     * Endpoint de ayuda que describe el sistema de calificación Saber Pro
     */
    @GetMapping("/ayuda/sistema-calificacion")
    public ResponseEntity<Map<String, Object>> obtenerAyudaSistemaCalificacion() {
        Map<String, Object> ayuda = new java.util.HashMap<>();

        ayuda.put("competenciasGenericas", Map.of(
            "descripcion", "Competencias obligatorias para todos los estudiantes",
            "modulos", List.of(
                Map.of("nombre", "Lectura Crítica", "preguntas", 35, "escala", "0-300 puntos"),
                Map.of("nombre", "Razonamiento Cuantitativo", "preguntas", 35, "escala", "0-300 puntos"),
                Map.of("nombre", "Competencias Ciudadanas", "preguntas", 35, "escala", "0-300 puntos"),
                Map.of("nombre", "Comunicación Escrita", "tipo", "Texto escrito", "escala", "0-300 puntos"),
                Map.of("nombre", "Inglés", "preguntas", 55, "escala", "A1, A2, B1, B2")
            )
        ));

        ayuda.put("competenciasEspecificasIngenieriadeSistemas", Map.of(
            "descripcion", "Competencias específicas para Ingeniería de Sistemas",
            "modulos", List.of(
                Map.of("nombre", "Diseño de Software", "escala", "0-300 puntos"),
                Map.of("nombre", "Formulación de Proyectos de Ingeniería", "escala", "0-300 puntos"),
                Map.of("nombre", "Pensamiento Científico", "escala", "0-300 puntos")
            )
        ));

        ayuda.put("nivelesDesempeno", Map.of(
            "escalaGenerica", "1 a 4 (siendo 4 el más alto)",
            "escalaIngles", "A1, A2, B1, B2 (siendo B2 el más alto)",
            "nota", "La escala cualitativa complementa los puntajes numéricos"
        ));

        ayuda.put("clasificacionPuntajes", List.of(
            Map.of("clasificacion", "BAJO", "rango", "0-99", "descripcion", "Requiere refuerzo significativo"),
            Map.of("clasificacion", "MEDIO", "rango", "100-144", "descripcion", "Por debajo del promedio nacional"),
            Map.of("clasificacion", "BUENO", "rango", "145-164", "descripcion", "En el promedio nacional (145-151)"),
            Map.of("clasificacion", "SOBRESALIENTE", "rango", "165-179", "descripcion", "Por encima del promedio"),
            Map.of("clasificacion", "EXCELENTE", "rango", "180-300", "descripcion", "Nivel élite nacional")
        ));

        ayuda.put("beneficios", Map.of(
            "excelente180", List.of(
                "Condonación total del crédito ICETEX",
                "Beca del 100% para posgrado",
                "Reconocimiento Ministerio de Educación",
                "Certificado del Gobierno Nacional",
                "Exención de derechos de grado"
            ),
            "sobresaliente165", List.of(
                "Beca del 30-50% para posgrado",
                "Posible condonación parcial ICETEX",
                "Descuento del 25-50% en derechos de grado"
            ),
            "bueno145", List.of(
                "Beca del 10-25% para posgrado",
                "Posible descuento en derechos de grado"
            )
        ));

        ayuda.put("promedioNacional", Map.of(
            "valor", "145-151 puntos",
            "anio", "2024",
            "fuente", "ICFES"
        ));

        return ResponseEntity.ok(ayuda);
    }
}