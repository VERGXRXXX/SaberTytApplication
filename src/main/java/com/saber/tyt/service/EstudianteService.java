package com.saber.tyt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.saber.tyt.model.Estudiante;
import com.saber.tyt.model.Role;
import com.saber.tyt.model.Usuario;
import com.saber.tyt.repository.EstudianteRepository;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private UsuarioService usuarioService;

    public List<Estudiante> obtenerTodos() {
        return estudianteRepository.findAll();
    }

    public List<Estudiante> obtenerActivos() {
        return estudianteRepository.findByActivo(true);
    }

    public Optional<Estudiante> obtenerPorId(String id) {
        return estudianteRepository.findById(id);
    }

    public Optional<Estudiante> obtenerPorNumeroIdentificacion(String numeroIdentificacion) {
        return estudianteRepository.findByNumeroIdentificacion(numeroIdentificacion);
    }

    public Optional<Estudiante> obtenerPorUsuarioId(String usuarioId) {
        return estudianteRepository.findByUsuarioId(usuarioId);
    }

    public List<Estudiante> buscarPorNombre(String termino) {
        return estudianteRepository.findByNombresContainingIgnoreCaseOrApellidosContainingIgnoreCase(
            termino, termino);
    }

    @Transactional
    public Estudiante crearEstudiante(Estudiante estudiante, String username, String password) {
        // Crear usuario asociado
        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        usuario.setPassword(password);
        usuario.setEmail(estudiante.getEmail());
        usuario.setRole(Role.ESTUDIANTE);

        Usuario usuarioCreado = usuarioService.crearUsuario(usuario);

        // Asociar usuario al estudiante
        estudiante.setUsuarioId(usuarioCreado.getId());

        return estudianteRepository.save(estudiante);
    }

    public Estudiante actualizarEstudiante(String id, Estudiante estudiante) {
        Optional<Estudiante> estudianteExistente = estudianteRepository.findById(id);
        if (estudianteExistente.isPresent()) {
            Estudiante est = estudianteExistente.get();
            est.setNumeroIdentificacion(estudiante.getNumeroIdentificacion());
            est.setNombres(estudiante.getNombres());
            est.setApellidos(estudiante.getApellidos());
            est.setEmail(estudiante.getEmail());
            est.setTelefono(estudiante.getTelefono());
            est.setFechaNacimiento(estudiante.getFechaNacimiento());
            est.setGrado(estudiante.getGrado());
            est.setJornada(estudiante.getJornada());
            est.setActivo(estudiante.isActivo());

            return estudianteRepository.save(est);
        }
        return null;
    }

    public void eliminarEstudiante(String id) {
        estudianteRepository.deleteById(id);
    }

    public boolean existeNumeroIdentificacion(String numeroIdentificacion) {
        return estudianteRepository.existsByNumeroIdentificacion(numeroIdentificacion);
    }
}