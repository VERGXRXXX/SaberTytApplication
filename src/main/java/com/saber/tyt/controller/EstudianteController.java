package com.saber.tyt.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.saber.tyt.model.Estudiante;
import com.saber.tyt.model.Resultado;
import com.saber.tyt.model.Usuario;
import com.saber.tyt.service.EstudianteService;
import com.saber.tyt.service.ResultadoService;
import com.saber.tyt.service.UsuarioService;

@Controller
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @Autowired
    private ResultadoService resultadoService;

    @Autowired
    private UsuarioService usuarioService;

    // ========== VISTAS WEB ==========

    @GetMapping("/coordinador/dashboard")
    public String dashboardCoordinador(Model model) {
        long totalEstudiantes = estudianteService.obtenerTodos().size();
        long totalResultados = resultadoService.obtenerTodos().size();

        model.addAttribute("totalEstudiantes", totalEstudiantes);
        model.addAttribute("totalResultados", totalResultados);

        return "coordinador/dashboard";
    }

    @GetMapping("/coordinador/estudiantes")
    public String gestionEstudiantes(Model model) {
        List<Estudiante> estudiantes = estudianteService.obtenerActivos();
        model.addAttribute("estudiantes", estudiantes);
        return "coordinador/estudiantes";
    }

    @GetMapping("/estudiante/resultados")
    public String resultadosEstudiante(Authentication authentication, Model model) {
        String username = authentication.getName();
        Optional<Usuario> usuario = usuarioService.obtenerPorUsername(username);

        if (usuario.isPresent()) {
            Optional<Estudiante> estudiante = estudianteService.obtenerPorUsuarioId(usuario.get().getId());
            if (estudiante.isPresent()) {
                List<Resultado> resultados = resultadoService.obtenerPorEstudiante(estudiante.get().getId());
                model.addAttribute("estudiante", estudiante.get());
                model.addAttribute("resultados", resultados);
            }
        }

        return "estudiante/resultados";
    }

    // ========== API REST - CRUD ESTUDIANTES ==========

    @GetMapping("/api/estudiantes")
    @ResponseBody
    public ResponseEntity<List<Estudiante>> listarEstudiantes() {
        List<Estudiante> estudiantes = estudianteService.obtenerTodos();
        return ResponseEntity.ok(estudiantes);
    }

    @GetMapping("/api/estudiantes/{id}")
    @ResponseBody
    public ResponseEntity<Estudiante> obtenerEstudiante(@PathVariable String id) {
        Optional<Estudiante> estudiante = estudianteService.obtenerPorId(id);
        return estudiante.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/api/estudiantes")
    @ResponseBody
    public ResponseEntity<?> crearEstudiante(@RequestBody Estudiante estudiante) {
        try {
            // Validar que no exista el número de identificación
            if (estudianteService.existeNumeroIdentificacion(estudiante.getNumeroIdentificacion())) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe un estudiante con ese número de identificación");
            }

            // Crear username automático
            String username = estudiante.getNumeroIdentificacion();
            String password = "estudiante" + estudiante.getNumeroIdentificacion().substring(0, 4);

            Estudiante nuevoEstudiante = estudianteService.crearEstudiante(estudiante, username, password);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEstudiante);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al crear estudiante: " + e.getMessage());
        }
    }

    @PutMapping("/api/estudiantes/{id}")
    @ResponseBody
    public ResponseEntity<?> actualizarEstudiante(@PathVariable String id,
                                                  @RequestBody Estudiante estudiante) {
        try {
            Estudiante estudianteActualizado = estudianteService.actualizarEstudiante(id, estudiante);
            if (estudianteActualizado != null) {
                return ResponseEntity.ok(estudianteActualizado);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al actualizar estudiante: " + e.getMessage());
        }
    }

    @DeleteMapping("/api/estudiantes/{id}")
    @ResponseBody
    public ResponseEntity<?> eliminarEstudiante(@PathVariable String id) {
        try {
            estudianteService.eliminarEstudiante(id);
            return ResponseEntity.ok().body("Estudiante eliminado correctamente");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Error al eliminar estudiante: " + e.getMessage());
        }
    }

    @GetMapping("/api/estudiantes/buscar")
    @ResponseBody
    public ResponseEntity<List<Estudiante>> buscarEstudiantes(@RequestParam String termino) {
        List<Estudiante> estudiantes = estudianteService.buscarPorNombre(termino);
        return ResponseEntity.ok(estudiantes);
    }
}