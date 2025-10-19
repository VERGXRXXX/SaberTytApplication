package com.saber.tyt.validator;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.saber.tyt.constants.SaberProConstants;
import com.saber.tyt.model.Resultado;

/**
 * Validador especializado para Resultados del Saber Pro
 * Implementa todas las reglas de validación según el sistema oficial
 */
@Component
public class ResultadoValidator {

    /**
     * Clase interna para representar errores de validación
     */
    public static class ValidationError {
        private String campo;
        private String mensaje;
        private String valorActual;
        private String valorEsperado;

        public ValidationError(String campo, String mensaje, String valorActual, String valorEsperado) {
            this.campo = campo;
            this.mensaje = mensaje;
            this.valorActual = valorActual;
            this.valorEsperado = valorEsperado;
        }

        public String getCampo() { return campo; }
        public String getMensaje() { return mensaje; }
        public String getValorActual() { return valorActual; }
        public String getValorEsperado() { return valorEsperado; }

        @Override
        public String toString() {
            return String.format("[%s] %s - Actual: %s, Esperado: %s",
                campo, mensaje, valorActual, valorEsperado);
        }
    }

    /**
     * Clase interna para representar el resultado de la validación
     */
    public static class ValidationResult {
        private boolean valido;
        private List<ValidationError> errores;

        public ValidationResult() {
            this.valido = true;
            this.errores = new ArrayList<>();
        }

        public void agregarError(ValidationError error) {
            this.valido = false;
            this.errores.add(error);
        }

        public boolean esValido() { return valido; }
        public List<ValidationError> getErrores() { return errores; }

        public String obtenerMensajeErrores() {
            if (valido) {
				return "Validación exitosa";
			}

            StringBuilder sb = new StringBuilder("Errores de validación encontrados:\n");
            for (ValidationError error : errores) {
                sb.append("- ").append(error.toString()).append("\n");
            }
            return sb.toString();
        }
    }

    /**
     * Valida un resultado completo según las reglas del Saber Pro
     */
    public ValidationResult validarResultado(Resultado resultado) {
        ValidationResult result = new ValidationResult();

        // Validar campos obligatorios
        validarCamposObligatorios(resultado, result);

        // Validar competencias genéricas
        validarCompetenciasGenericas(resultado, result);

        // Validar competencias específicas
        validarCompetenciasEspecificas(resultado, result);

        // Validar niveles de desempeño
        validarNivelesDesempeno(resultado, result);

        // Validar consistencia de datos
        validarConsistencia(resultado, result);

        return result;
    }

    /**
     * Valida que los campos obligatorios estén presentes
     */
    private void validarCamposObligatorios(Resultado resultado, ValidationResult result) {
        if (resultado.getEstudianteId() == null || resultado.getEstudianteId().isEmpty()) {
            result.agregarError(new ValidationError(
                "estudianteId",
                "El ID del estudiante es obligatorio",
                "null o vacío",
                "ID válido"
            ));
        }

        if (resultado.getFechaPrueba() == null) {
            result.agregarError(new ValidationError(
                "fechaPrueba",
                "La fecha de la prueba es obligatoria",
                "null",
                "Fecha válida"
            ));
        }

        if (resultado.getPeriodoAcademico() == null || resultado.getPeriodoAcademico().isEmpty()) {
            result.agregarError(new ValidationError(
                "periodoAcademico",
                "El período académico es obligatorio",
                "null o vacío",
                "Período válido (ej: 2024-2)"
            ));
        }
    }

    /**
     * Valida las competencias genéricas
     */
    private void validarCompetenciasGenericas(Resultado resultado, ValidationResult result) {
        // Lectura Crítica
        if (!validarPuntaje(resultado.getLecturaCritica())) {
            result.agregarError(new ValidationError(
                "lecturaCritica",
                "Puntaje inválido para Lectura Crítica",
                String.valueOf(resultado.getLecturaCritica()),
                "0-300 puntos"
            ));
        }

        // Razonamiento Cuantitativo
        if (!validarPuntaje(resultado.getRazonamientoCuantitativo())) {
            result.agregarError(new ValidationError(
                "razonamientoCuantitativo",
                "Puntaje inválido para Razonamiento Cuantitativo",
                String.valueOf(resultado.getRazonamientoCuantitativo()),
                "0-300 puntos"
            ));
        }

        // Competencias Ciudadanas
        if (!validarPuntaje(resultado.getCompetenciasCiudadanas())) {
            result.agregarError(new ValidationError(
                "competenciasCiudadanas",
                "Puntaje inválido para Competencias Ciudadanas",
                String.valueOf(resultado.getCompetenciasCiudadanas()),
                "0-300 puntos"
            ));
        }

        // Comunicación Escrita
        if (!validarPuntaje(resultado.getComunicacionEscrita())) {
            result.agregarError(new ValidationError(
                "comunicacionEscrita",
                "Puntaje inválido para Comunicación Escrita",
                String.valueOf(resultado.getComunicacionEscrita()),
                "0-300 puntos"
            ));
        }

        // Inglés (nivel)
        if (resultado.getNivelIngles() != null &&
            !SaberProConstants.esNivelInglesValido(resultado.getNivelIngles())) {
            result.agregarError(new ValidationError(
                "nivelIngles",
                "Nivel de inglés inválido",
                resultado.getNivelIngles(),
                "A1, A2, B1, o B2"
            ));
        }

        // Inglés (puntaje convertido)
        if (!validarPuntaje(resultado.getPuntajeIngles())) {
            result.agregarError(new ValidationError(
                "puntajeIngles",
                "Puntaje de inglés inválido",
                String.valueOf(resultado.getPuntajeIngles()),
                "0-300 puntos"
            ));
        }
    }

    /**
     * Valida las competencias específicas de Ingeniería de Sistemas
     */
    private void validarCompetenciasEspecificas(Resultado resultado, ValidationResult result) {
        // Diseño de Software
        if (resultado.getDisenoSoftware() != null &&
            !validarPuntaje(resultado.getDisenoSoftware())) {
            result.agregarError(new ValidationError(
                "disenoSoftware",
                "Puntaje inválido para Diseño de Software",
                String.valueOf(resultado.getDisenoSoftware()),
                "0-300 puntos"
            ));
        }

        // Formulación de Proyectos
        if (resultado.getFormulacionProyectosIngenieria() != null &&
            !validarPuntaje(resultado.getFormulacionProyectosIngenieria())) {
            result.agregarError(new ValidationError(
                "formulacionProyectosIngenieria",
                "Puntaje inválido para Formulación de Proyectos",
                String.valueOf(resultado.getFormulacionProyectosIngenieria()),
                "0-300 puntos"
            ));
        }

        // Pensamiento Científico
        if (resultado.getPensamientoCientifico() != null &&
            !validarPuntaje(resultado.getPensamientoCientifico())) {
            result.agregarError(new ValidationError(
                "pensamientoCientifico",
                "Puntaje inválido para Pensamiento Científico",
                String.valueOf(resultado.getPensamientoCientifico()),
                "0-300 puntos"
            ));
        }
    }

    /**
     * Valida los niveles de desempeño
     */
    private void validarNivelesDesempeno(Resultado resultado, ValidationResult result) {
        if (resultado.getNivelLecturaCritica() != null &&
            !SaberProConstants.esNivelValido(resultado.getNivelLecturaCritica())) {
            result.agregarError(new ValidationError(
                "nivelLecturaCritica",
                "Nivel inválido para Lectura Crítica",
                String.valueOf(resultado.getNivelLecturaCritica()),
                "1-4"
            ));
        }

        if (resultado.getNivelRazonamientoQuantitativo() != null &&
            !SaberProConstants.esNivelValido(resultado.getNivelRazonamientoQuantitativo())) {
            result.agregarError(new ValidationError(
                "nivelRazonamientoQuantitativo",
                "Nivel inválido para Razonamiento Cuantitativo",
                String.valueOf(resultado.getNivelRazonamientoQuantitativo()),
                "1-4"
            ));
        }

        if (resultado.getNivelCompetenciasCiudadanas() != null &&
            !SaberProConstants.esNivelValido(resultado.getNivelCompetenciasCiudadanas())) {
            result.agregarError(new ValidationError(
                "nivelCompetenciasCiudadanas",
                "Nivel inválido para Competencias Ciudadanas",
                String.valueOf(resultado.getNivelCompetenciasCiudadanas()),
                "1-4"
            ));
        }

        if (resultado.getNivelComunicacionEscrita() != null &&
            !SaberProConstants.esNivelValido(resultado.getNivelComunicacionEscrita())) {
            result.agregarError(new ValidationError(
                "nivelComunicacionEscrita",
                "Nivel inválido para Comunicación Escrita",
                String.valueOf(resultado.getNivelComunicacionEscrita()),
                "1-4"
            ));
        }

        // Validar niveles de competencias específicas
        if (resultado.getNivelDisenoSoftware() != null &&
            !SaberProConstants.esNivelValido(resultado.getNivelDisenoSoftware())) {
            result.agregarError(new ValidationError(
                "nivelDisenoSoftware",
                "Nivel inválido para Diseño de Software",
                String.valueOf(resultado.getNivelDisenoSoftware()),
                "1-4"
            ));
        }

        if (resultado.getNivelFormulacionProyectos() != null &&
            !SaberProConstants.esNivelValido(resultado.getNivelFormulacionProyectos())) {
            result.agregarError(new ValidationError(
                "nivelFormulacionProyectos",
                "Nivel inválido para Formulación de Proyectos",
                String.valueOf(resultado.getNivelFormulacionProyectos()),
                "1-4"
            ));
        }

        if (resultado.getNivelPensamientoCientifico() != null &&
            !SaberProConstants.esNivelValido(resultado.getNivelPensamientoCientifico())) {
            result.agregarError(new ValidationError(
                "nivelPensamientoCientifico",
                "Nivel inválido para Pensamiento Científico",
                String.valueOf(resultado.getNivelPensamientoCientifico()),
                "1-4"
            ));
        }
    }

    /**
     * Valida la consistencia entre diferentes campos
     */
    private void validarConsistencia(Resultado resultado, ValidationResult result) {
        // Verificar que si hay nivel de inglés, también haya puntaje
        if (resultado.getNivelIngles() != null && resultado.getPuntajeIngles() == null) {
            result.agregarError(new ValidationError(
                "consistenciaIngles",
                "Si hay nivel de inglés, debe haber puntaje de inglés",
                "nivelIngles presente, puntajeIngles ausente",
                "Ambos campos deben estar presentes"
            ));
        }

        // Advertencia si no hay competencias específicas
        if (resultado.getDisenoSoftware() == null &&
            resultado.getFormulacionProyectosIngenieria() == null &&
            resultado.getPensamientoCientifico() == null) {
            // No es error crítico, pero se puede notificar
            // Las competencias específicas son opcionales según la configuración
        }

        // Verificar que el puntaje global sea coherente si está presente
        if (resultado.getPuntajeGlobal() != null) {
            if (resultado.getPuntajeGlobal() < 0 || resultado.getPuntajeGlobal() > 300) {
                result.agregarError(new ValidationError(
                    "puntajeGlobal",
                    "Puntaje global fuera de rango",
                    String.valueOf(resultado.getPuntajeGlobal()),
                    "0-300 puntos"
                ));
            }
        }
    }

    /**
     * Valida que un puntaje esté en el rango correcto (0-300) o sea null
     */
    private boolean validarPuntaje(Double puntaje) {
        return puntaje == null ||
               (puntaje >= SaberProConstants.PUNTAJE_MINIMO &&
                puntaje <= SaberProConstants.PUNTAJE_MAXIMO);
    }

    /**
     * Valida solo las competencias genéricas (útil para estudiantes que aún no presentan específicas)
     */
    public ValidationResult validarSoloCompetenciasGenericas(Resultado resultado) {
        ValidationResult result = new ValidationResult();
        validarCamposObligatorios(resultado, result);
        validarCompetenciasGenericas(resultado, result);
        return result;
    }

    /**
     * Valida que el resultado cumpla con el puntaje mínimo para graduación
     */
    public boolean cumpleRequisitoGraduacion(Resultado resultado) {
        if (resultado.getPuntajeGlobalGenerico() == null) {
            return false;
        }
        return resultado.getPuntajeGlobalGenerico() >= SaberProConstants.PUNTAJE_MINIMO_GRADUACION;
    }

    /**
     * Genera un reporte detallado de validación
     */
    public String generarReporteValidacion(Resultado resultado) {
        ValidationResult validacion = validarResultado(resultado);

        StringBuilder reporte = new StringBuilder();
        reporte.append("===== REPORTE DE VALIDACIÓN SABER PRO =====\n\n");
        reporte.append("Estudiante: ").append(resultado.getNombreEstudiante()).append("\n");
        reporte.append("Período: ").append(resultado.getPeriodoAcademico()).append("\n");
        reporte.append("Estado: ").append(validacion.esValido() ? "✅ VÁLIDO" : "❌ INVÁLIDO").append("\n\n");

        if (!validacion.esValido()) {
            reporte.append("ERRORES ENCONTRADOS:\n");
            for (ValidationError error : validacion.getErrores()) {
                reporte.append("  ").append(error.toString()).append("\n");
            }
        } else {
            reporte.append("✅ Todas las validaciones pasaron correctamente\n");
            reporte.append("\nCOMPETENCIAS GENÉRICAS:\n");
            agregarInfoCompetencia(reporte, "Lectura Crítica", resultado.getLecturaCritica());
            agregarInfoCompetencia(reporte, "Razonamiento Cuantitativo", resultado.getRazonamientoCuantitativo());
            agregarInfoCompetencia(reporte, "Competencias Ciudadanas", resultado.getCompetenciasCiudadanas());
            agregarInfoCompetencia(reporte, "Comunicación Escrita", resultado.getComunicacionEscrita());
            reporte.append("  Inglés: ").append(resultado.getNivelIngles()).append("\n");

            reporte.append("\nCOMPETENCIAS ESPECÍFICAS:\n");
            agregarInfoCompetencia(reporte, "Diseño de Software", resultado.getDisenoSoftware());
            agregarInfoCompetencia(reporte, "Formulación de Proyectos", resultado.getFormulacionProyectosIngenieria());
            agregarInfoCompetencia(reporte, "Pensamiento Científico", resultado.getPensamientoCientifico());

            reporte.append("\nPUNTAJE GLOBAL: ").append(resultado.getPuntajeGlobal()).append("\n");
            reporte.append("CLASIFICACIÓN: ").append(resultado.getClasificacionDesempeno()).append("\n");
            reporte.append("Cumple requisito graduación: ")
                   .append(cumpleRequisitoGraduacion(resultado) ? "SÍ" : "NO").append("\n");
        }

        return reporte.toString();
    }

    private void agregarInfoCompetencia(StringBuilder reporte, String nombre, Double puntaje) {
        reporte.append("  ").append(nombre).append(": ");
        if (puntaje != null) {
            reporte.append(puntaje).append(" puntos\n");
        } else {
            reporte.append("No presentado\n");
        }
    }
}