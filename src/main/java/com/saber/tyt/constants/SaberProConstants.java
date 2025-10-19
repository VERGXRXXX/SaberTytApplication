package com.saber.tyt.constants;

/**
 * Constantes del Sistema Saber Pro Real de Colombia
 * Basado en información oficial del ICFES 2024-2025
 */
public class SaberProConstants {

    // ===== RANGOS DE PUNTAJES =====

    public static final double PUNTAJE_MINIMO = 0.0;
    public static final double PUNTAJE_MAXIMO = 300.0;

    // Rangos de clasificación según promedio nacional
    public static final double RANGO_BAJO_MAX = 99.0;
    public static final double RANGO_MEDIO_MAX = 144.0;
    public static final double RANGO_BUENO_MIN = 145.0;
    public static final double RANGO_BUENO_MAX = 164.0;
    public static final double RANGO_SOBRESALIENTE_MIN = 165.0;
    public static final double RANGO_SOBRESALIENTE_MAX = 179.0;
    public static final double RANGO_EXCELENTE_MIN = 180.0;

    // Promedio nacional de referencia (ICFES 2024)
    public static final double PROMEDIO_NACIONAL_2024 = 146.0;
    public static final double PROMEDIO_NACIONAL_2023 = 151.0;
    public static final double PROMEDIO_NACIONAL_2022 = 154.4;

    // ===== NIVELES DE DESEMPEÑO =====

    public static final int NIVEL_MINIMO = 1;
    public static final int NIVEL_MAXIMO = 4;

    // Niveles de inglés
    public static final String[] NIVELES_INGLES = {"A-", "A1", "A2", "B1", "B+", "B2"};
    public static final String NIVEL_INGLES_BAJO = "A1";
    public static final String NIVEL_INGLES_MEDIO_BAJO = "A2";
    public static final String NIVEL_INGLES_MEDIO = "B1";
    public static final String NIVEL_INGLES_ALTO = "B2";

    // Conversión de niveles de inglés a puntaje numérico
    public static final double PUNTAJE_INGLES_A1 = 100.0;
    public static final double PUNTAJE_INGLES_A2 = 150.0;
    public static final double PUNTAJE_INGLES_B1 = 200.0;
    public static final double PUNTAJE_INGLES_B2 = 250.0;

    // ===== COMPETENCIAS GENÉRICAS =====

    public static final String COMPETENCIA_LECTURA_CRITICA = "Lectura Crítica";
    public static final String COMPETENCIA_RAZONAMIENTO_CUANTITATIVO = "Razonamiento Cuantitativo";
    public static final String COMPETENCIA_COMPETENCIAS_CIUDADANAS = "Competencias Ciudadanas";
    public static final String COMPETENCIA_COMUNICACION_ESCRITA = "Comunicación Escrita";
    public static final String COMPETENCIA_INGLES = "Inglés";

    // Cantidad de preguntas por competencia genérica
    public static final int PREGUNTAS_LECTURA_CRITICA = 35;
    public static final int PREGUNTAS_RAZONAMIENTO_CUANTITATIVO = 35;
    public static final int PREGUNTAS_COMPETENCIAS_CIUDADANAS = 35;
    public static final int PREGUNTAS_INGLES = 55;

    // ===== COMPETENCIAS ESPECÍFICAS - INGENIERÍA DE SISTEMAS =====

    public static final String COMPETENCIA_DISENO_SOFTWARE = "Diseño de Software";
    public static final String COMPETENCIA_FORMULACION_PROYECTOS = "Formulación de Proyectos de Ingeniería";
    public static final String COMPETENCIA_PENSAMIENTO_CIENTIFICO = "Pensamiento Científico";

    // ===== CLASIFICACIONES DE DESEMPEÑO =====

    public static final String CLASIFICACION_BAJO = "BAJO";
    public static final String CLASIFICACION_MEDIO = "MEDIO";
    public static final String CLASIFICACION_BUENO = "BUENO";
    public static final String CLASIFICACION_SOBRESALIENTE = "SOBRESALIENTE";
    public static final String CLASIFICACION_EXCELENTE = "EXCELENTE";
    public static final String CLASIFICACION_SIN_CLASIFICAR = "SIN_CLASIFICAR";

    // ===== BENEFICIOS Y REQUISITOS =====

    // Puntajes mínimos para elegibilidad de beneficios
    public static final double PUNTAJE_MINIMO_BECAS = 165.0;
    public static final double PUNTAJE_MINIMO_CONDONACION_ICETEX = 180.0;
    public static final double PUNTAJE_MINIMO_GRADUACION = 146.0; // Promedio nacional año anterior

    // Porcentajes de becas según puntaje
    public static final int BECA_PORCENTAJE_EXCELENTE = 100;
    public static final int BECA_PORCENTAJE_SOBRESALIENTE_MAX = 50;
    public static final int BECA_PORCENTAJE_SOBRESALIENTE_MIN = 30;
    public static final int BECA_PORCENTAJE_BUENO_MAX = 25;
    public static final int BECA_PORCENTAJE_BUENO_MIN = 10;

    // ===== TIEMPOS DE PRUEBA =====

    public static final int TIEMPO_COMPETENCIAS_GENERICAS_MINUTOS = 260; // 4 horas 20 minutos
    public static final int TIEMPO_PLANEAR_COMUNICACION_ESCRITA_MINUTOS = 10;
    public static final int TIEMPO_ESCRIBIR_COMUNICACION_ESCRITA_MINUTOS = 30;
    public static final int TIEMPO_MODULO_ESPECIFICO_MINUTOS = 60; // Aproximado por módulo

    // ===== COSTOS (2025) =====

    public static final int COSTO_MODULOS_GENERICOS = 185000; // COP
    public static final int COSTO_CON_MODULOS_ESPECIFICOS = 230000; // COP

    // ===== MENSAJES DE AYUDA =====

    public static final String MENSAJE_VALIDACION_PUNTAJE =
        "Los puntajes deben estar entre 0 y 300 puntos según el sistema Saber Pro";

    public static final String MENSAJE_VALIDACION_NIVEL =
        "Los niveles deben estar entre 1 y 4, o A1-B2 para inglés según el sistema Saber Pro";

    public static final String MENSAJE_EXCELENTE =
        "🏆 EXCELENTE - Nivel élite nacional. Elegible para máximos beneficios";

    public static final String MENSAJE_SOBRESALIENTE =
        "🌟 SOBRESALIENTE - Muy por encima del promedio nacional";

    public static final String MENSAJE_BUENO =
        "👍 BUENO - En el promedio nacional";

    public static final String MENSAJE_MEDIO =
        "⚠️ MEDIO - Por debajo del promedio nacional. Requiere mejora";

    public static final String MENSAJE_BAJO =
        "⚠️ BAJO - Requiere refuerzo significativo";

    // ===== DESCRIPCIONES DE BENEFICIOS =====

    public static final String[] BENEFICIOS_EXCELENTE = {
        "Condonación total del crédito ICETEX",
        "Beca del 100% para posgrado en universidades participantes",
        "Reconocimiento en 'La Noche de los Mejores' del Ministerio de Educación",
        "Certificado del Gobierno Nacional",
        "Exención del pago de derechos de grado",
        "Prioridad en becas internacionales",
        "Reconocimiento público institucional"
    };

    public static final String[] BENEFICIOS_SOBRESALIENTE = {
        "Beca del 30-50% para posgrado",
        "Posible condonación parcial de crédito ICETEX",
        "Descuento del 25-50% en derechos de grado",
        "Reconocimiento institucional",
        "Prioridad en programas de intercambio"
    };

    public static final String[] BENEFICIOS_BUENO = {
        "Beca del 10-25% para posgrado",
        "Posible descuento en derechos de grado",
        "Reconocimiento institucional (en algunas universidades)"
    };

    // ===== ENLACES ÚTILES =====

    public static final String URL_ICFES = "https://www.icfes.gov.co";
    public static final String URL_SIMULADOR = "https://demoplexi.icfes.gov.co/preIcfes";
    public static final String URL_RESULTADOS = "https://www.icfes.gov.co/resultados";

    // ===== INFORMACIÓN DE CONTACTO =====

    public static final String ICFES_LINEA_NACIONAL = "018000 519535";
    public static final String ICFES_LINEA_BOGOTA = "(601) 484 1460";
    public static final String ICFES_EMAIL = "atencionalciudadano@icfes.gov.co";

    // Constructor privado para evitar instanciación
    private SaberProConstants() {
        throw new IllegalStateException("Clase de constantes - no debe ser instanciada");
    }

    // ===== MÉTODOS UTILITARIOS =====

    /**
     * Valida si un puntaje está en el rango válido del Saber Pro
     */
    public static boolean esPuntajeValido(Double puntaje) {
        return puntaje != null && puntaje >= PUNTAJE_MINIMO && puntaje <= PUNTAJE_MAXIMO;
    }

    /**
     * Valida si un nivel está en el rango válido (1-4)
     */
    public static boolean esNivelValido(Integer nivel) {
        return nivel != null && nivel >= NIVEL_MINIMO && nivel <= NIVEL_MAXIMO;
    }

    /**
     * Valida si un nivel de inglés es válido
     */
    public static boolean esNivelInglesValido(String nivel) {
        if (nivel == null) {
			return false;
		}
        for (String nivelValido : NIVELES_INGLES) {
            if (nivelValido.equalsIgnoreCase(nivel)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Obtiene el mensaje de clasificación según el puntaje
     */
    public static String obtenerMensajeClasificacion(String clasificacion) {
        switch (clasificacion) {
            case CLASIFICACION_EXCELENTE:
                return MENSAJE_EXCELENTE;
            case CLASIFICACION_SOBRESALIENTE:
                return MENSAJE_SOBRESALIENTE;
            case CLASIFICACION_BUENO:
                return MENSAJE_BUENO;
            case CLASIFICACION_MEDIO:
                return MENSAJE_MEDIO;
            case CLASIFICACION_BAJO:
                return MENSAJE_BAJO;
            default:
                return "Clasificación no disponible";
        }
    }

    /**
     * Obtiene los beneficios según la clasificación
     */
    public static String[] obtenerBeneficios(String clasificacion) {
        switch (clasificacion) {
            case CLASIFICACION_EXCELENTE:
                return BENEFICIOS_EXCELENTE;
            case CLASIFICACION_SOBRESALIENTE:
                return BENEFICIOS_SOBRESALIENTE;
            case CLASIFICACION_BUENO:
                return BENEFICIOS_BUENO;
            default:
                return new String[0];
        }
    }

    /**
     * Calcula la diferencia porcentual con el promedio nacional
     */
    public static double calcularDiferenciaConPromedioNacional(Double puntaje) {
        if (puntaje == null) {
			return 0.0;
		}
        return ((puntaje - PROMEDIO_NACIONAL_2024) / PROMEDIO_NACIONAL_2024) * 100;
    }

    /**
     * Determina si el puntaje está por encima del promedio nacional
     */
    public static boolean estaSobrePromedioNacional(Double puntaje) {
        return puntaje != null && puntaje >= PROMEDIO_NACIONAL_2024;
    }

    /**
     * Obtiene el valor estimado de beneficios en COP según clasificación
     */
    public static String obtenerValorEstimadoBeneficios(String clasificacion) {
        switch (clasificacion) {
            case CLASIFICACION_EXCELENTE:
                return "$50,000,000 - $100,000,000 COP";
            case CLASIFICACION_SOBRESALIENTE:
                return "$10,000,000 - $30,000,000 COP";
            case CLASIFICACION_BUENO:
                return "$2,000,000 - $8,000,000 COP";
            default:
                return "No aplica";
        }
    }
}