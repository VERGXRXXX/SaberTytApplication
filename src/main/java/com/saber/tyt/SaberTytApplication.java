package com.saber.tyt;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import com.saber.tyt.model.Estudiante;
import com.saber.tyt.model.Resultado;
import com.saber.tyt.model.Role;
import com.saber.tyt.model.Usuario;
import com.saber.tyt.service.EstudianteService;
import com.saber.tyt.service.ResultadoService;
import com.saber.tyt.service.UsuarioService;

@SpringBootApplication
@EnableMongoRepositories
public class SaberTytApplication {

    private static final Logger logger = LoggerFactory.getLogger(SaberTytApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(SaberTytApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UsuarioService usuarioService,
                          EstudianteService estudianteService,
                          ResultadoService resultadoService) {
        return args -> {
            logger.info("=================================================");
            logger.info("INICIALIZANDO SISTEMA SABER PRO");
            logger.info("Sistema Real Actualizado - ICFES 2024-2025");
            logger.info("=================================================");

            // Crear usuario coordinador si no existe
            if (!usuarioService.existeUsername("coordinador")) {
                Usuario coordinador = new Usuario();
                coordinador.setUsername("coordinador");
                coordinador.setPassword("admin123");
                coordinador.setEmail("coordinador@saber.edu.co");
                coordinador.setRole(Role.COORDINADOR);
                coordinador.setActivo(true);

                usuarioService.crearUsuario(coordinador);
                logger.info("✓ Usuario coordinador creado");
                logger.info("  Username: coordinador");
                logger.info("  Password: admin123");
            }

            // Crear estudiante de prueba 1 si no existe
            if (!estudianteService.existeNumeroIdentificacion("1098765432")) {
                Estudiante estudiante = new Estudiante();
                estudiante.setNumeroIdentificacion("1098765432");
                estudiante.setNombres("Juan Carlos");
                estudiante.setApellidos("Pérez González");
                estudiante.setEmail("estudiante1@saber.edu.co");
                estudiante.setTelefono("3001234567");
                estudiante.setFechaNacimiento(LocalDate.of(2003, 5, 15));
                estudiante.setGrado("Ingeniería de Sistemas");
                estudiante.setJornada("Diurna");
                estudiante.setActivo(true);

                Estudiante estudianteCreado = estudianteService.crearEstudiante(
                    estudiante, "estudiante1", "estudiante123");

                logger.info("✓ Estudiante de prueba 1 creado");
                logger.info("  Username: estudiante1");
                logger.info("  Password: estudiante123");

                // Crear resultado SOBRESALIENTE para este estudiante
                Resultado resultado = new Resultado();
                resultado.setEstudianteId(estudianteCreado.getId());
                resultado.setNombreEstudiante(estudianteCreado.getNombreCompleto());
                resultado.setFechaPrueba(LocalDate.now().minusMonths(1));
                resultado.setPeriodoAcademico("2025-1");

                // COMPETENCIAS GENÉRICAS (Sistema Saber Pro Real)
                resultado.setLecturaCritica(175.0);
                resultado.setRazonamientoCuantitativo(168.0);
                resultado.setCompetenciasCiudadanas(172.0);
                resultado.setComunicacionEscrita(170.0);
                resultado.setNivelIngles("B1");

                // COMPETENCIAS ESPECÍFICAS (Ingeniería de Sistemas)
                resultado.setDisenoSoftware(178.0);
                resultado.setFormulacionProyectosIngenieria(172.0);
                resultado.setPensamientoCientifico(175.0);

                // NIVELES DE DESEMPEÑO (1-4)
                resultado.setNivelLecturaCritica(3);
                resultado.setNivelRazonamientoQuantitativo(3);
                resultado.setNivelCompetenciasCiudadanas(3);
                resultado.setNivelComunicacionEscrita(3);
                resultado.setNivelDisenoSoftware(4);
                resultado.setNivelFormulacionProyectos(3);
                resultado.setNivelPensamientoCientifico(3);

                resultado.setObservaciones("Desempeño SOBRESALIENTE. Elegible para becas de posgrado.");

                Resultado resultadoGuardado = resultadoService.crearResultado(resultado);
                logger.info("✓ Resultado SOBRESALIENTE creado");
                logger.info("  Puntaje Global: " + String.format("%.2f", resultadoGuardado.getPuntajeGlobal()));
                logger.info("  Clasificación: " + resultadoGuardado.getClasificacionDesempeno());
                logger.info("  Elegible Becas: " + resultadoGuardado.getElegibleBecas());
            }

            // Crear estudiante de prueba 2 - EXCELENTE
            if (!estudianteService.existeNumeroIdentificacion("1098765433")) {
                Estudiante estudiante2 = new Estudiante();
                estudiante2.setNumeroIdentificacion("1098765433");
                estudiante2.setNombres("María Fernanda");
                estudiante2.setApellidos("Rodríguez Sánchez");
                estudiante2.setEmail("estudiante2@saber.edu.co");
                estudiante2.setTelefono("3009876543");
                estudiante2.setFechaNacimiento(LocalDate.of(2003, 8, 22));
                estudiante2.setGrado("Ingeniería de Sistemas");
                estudiante2.setJornada("Diurna");
                estudiante2.setActivo(true);

                Estudiante estudiante2Creado = estudianteService.crearEstudiante(
                    estudiante2, "estudiante2", "estudiante123");

                logger.info("✓ Estudiante de prueba 2 creado");
                logger.info("  Username: estudiante2");
                logger.info("  Password: estudiante123");

                // Crear resultado EXCELENTE para este estudiante
                Resultado resultado2 = new Resultado();
                resultado2.setEstudianteId(estudiante2Creado.getId());
                resultado2.setNombreEstudiante(estudiante2Creado.getNombreCompleto());
                resultado2.setFechaPrueba(LocalDate.now().minusMonths(1));
                resultado2.setPeriodoAcademico("2025-1");

                // COMPETENCIAS GENÉRICAS - Puntajes altos
                resultado2.setLecturaCritica(195.0);
                resultado2.setRazonamientoCuantitativo(188.0);
                resultado2.setCompetenciasCiudadanas(192.0);
                resultado2.setComunicacionEscrita(185.0);
                resultado2.setNivelIngles("B2");

                // COMPETENCIAS ESPECÍFICAS - Puntajes altos
                resultado2.setDisenoSoftware(190.0);
                resultado2.setFormulacionProyectosIngenieria(185.0);
                resultado2.setPensamientoCientifico(188.0);

                // NIVELES DE DESEMPEÑO - Nivel 4 en todos
                resultado2.setNivelLecturaCritica(4);
                resultado2.setNivelRazonamientoQuantitativo(4);
                resultado2.setNivelCompetenciasCiudadanas(4);
                resultado2.setNivelComunicacionEscrita(4);
                resultado2.setNivelDisenoSoftware(4);
                resultado2.setNivelFormulacionProyectos(4);
                resultado2.setNivelPensamientoCientifico(4);

                resultado2.setObservaciones("Desempeño EXCELENTE - Nivel élite nacional. Elegible para condonación ICETEX y máximos beneficios.");

                Resultado resultado2Guardado = resultadoService.crearResultado(resultado2);
                logger.info("✓ Resultado EXCELENTE creado");
                logger.info("  Puntaje Global: " + String.format("%.2f", resultado2Guardado.getPuntajeGlobal()));
                logger.info("  Clasificación: " + resultado2Guardado.getClasificacionDesempeno());
                logger.info("  Elegible Condonación ICETEX: " + resultado2Guardado.getElegibleCondonacionICETEX());
            }

            // Crear estudiante de prueba 3 - BUENO (Promedio nacional)
            if (!estudianteService.existeNumeroIdentificacion("1098765434")) {
                Estudiante estudiante3 = new Estudiante();
                estudiante3.setNumeroIdentificacion("1098765434");
                estudiante3.setNombres("Carlos Andrés");
                estudiante3.setApellidos("Martínez López");
                estudiante3.setEmail("estudiante3@saber.edu.co");
                estudiante3.setTelefono("3007654321");
                estudiante3.setFechaNacimiento(LocalDate.of(2003, 3, 10));
                estudiante3.setGrado("Ingeniería de Sistemas");
                estudiante3.setJornada("Diurna");
                estudiante3.setActivo(true);

                Estudiante estudiante3Creado = estudianteService.crearEstudiante(
                    estudiante3, "estudiante3", "estudiante123");

                logger.info("✓ Estudiante de prueba 3 creado");
                logger.info("  Username: estudiante3");
                logger.info("  Password: estudiante123");

                // Crear resultado BUENO (promedio nacional) para este estudiante
                Resultado resultado3 = new Resultado();
                resultado3.setEstudianteId(estudiante3Creado.getId());
                resultado3.setNombreEstudiante(estudiante3Creado.getNombreCompleto());
                resultado3.setFechaPrueba(LocalDate.now().minusMonths(1));
                resultado3.setPeriodoAcademico("2025-1");

                // COMPETENCIAS GENÉRICAS - En promedio nacional
                resultado3.setLecturaCritica(155.0);
                resultado3.setRazonamientoCuantitativo(148.0);
                resultado3.setCompetenciasCiudadanas(152.0);
                resultado3.setComunicacionEscrita(150.0);
                resultado3.setNivelIngles("B1");

                // COMPETENCIAS ESPECÍFICAS
                resultado3.setDisenoSoftware(158.0);
                resultado3.setFormulacionProyectosIngenieria(152.0);
                resultado3.setPensamientoCientifico(155.0);

                // NIVELES DE DESEMPEÑO
                resultado3.setNivelLecturaCritica(3);
                resultado3.setNivelRazonamientoQuantitativo(2);
                resultado3.setNivelCompetenciasCiudadanas(3);
                resultado3.setNivelComunicacionEscrita(2);
                resultado3.setNivelDisenoSoftware(3);
                resultado3.setNivelFormulacionProyectos(2);
                resultado3.setNivelPensamientoCientifico(3);

                resultado3.setObservaciones("Desempeño BUENO - En el promedio nacional (146 pts).");

                Resultado resultado3Guardado = resultadoService.crearResultado(resultado3);
                logger.info("✓ Resultado BUENO (promedio) creado");
                logger.info("  Puntaje Global: " + String.format("%.2f", resultado3Guardado.getPuntajeGlobal()));
                logger.info("  Clasificación: " + resultado3Guardado.getClasificacionDesempeno());
            }

            logger.info("=================================================");
            logger.info("SISTEMA SABER PRO INICIADO CORRECTAMENTE");
            logger.info("");
            logger.info("📊 Sistema actualizado con competencias reales:");
            logger.info("   - 5 Competencias Genéricas (Lectura, Razonamiento, Ciudadanas, Escrita, Inglés)");
            logger.info("   - 3 Competencias Específicas (Diseño Software, Proyectos, Pensamiento Científico)");
            logger.info("   - Escala oficial: 0-300 puntos por módulo");
            logger.info("   - Niveles: 1-4 (o A1-B2 para inglés)");
            logger.info("   - Clasificaciones: Bajo, Medio, Bueno, Sobresaliente, Excelente");
            logger.info("");
            logger.info("🎓 Estudiantes de ejemplo creados:");
            logger.info("   1. estudiante1 (SOBRESALIENTE - Elegible becas)");
            logger.info("   2. estudiante2 (EXCELENTE - Elegible condonación ICETEX)");
            logger.info("   3. estudiante3 (BUENO - Promedio nacional)");
            logger.info("");
            logger.info("📝 Promedio Nacional de Referencia: 146 puntos (ICFES 2024)");
            logger.info("");
            logger.info("🌐 Acceder a: http://localhost:8127");
            logger.info("👤 Coordinador: coordinador / admin123");
            logger.info("");
            logger.info("📚 Endpoints disponibles:");
            logger.info("   GET  /api/resultados/{id}/beneficios - Ver beneficios por resultado");
            logger.info("   GET  /api/resultados/estadisticas/generales - Estadísticas completas");
            logger.info("   GET  /api/resultados/ayuda/sistema-calificacion - Ayuda del sistema");
            logger.info("=================================================");
        };
    }
}