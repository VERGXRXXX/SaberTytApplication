package com.saber.tyt.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.saber.tyt.model.Usuario;
import com.saber.tyt.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> obtenerPorId(String id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> obtenerPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    public Usuario crearUsuario(Usuario usuario) {
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuario.setFechaCreacion(LocalDateTime.now());
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizarUsuario(String id, Usuario usuario) {
        Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);
        if (usuarioExistente.isPresent()) {
            Usuario usr = usuarioExistente.get();
            usr.setUsername(usuario.getUsername());
            usr.setEmail(usuario.getEmail());
            usr.setRole(usuario.getRole());
            usr.setActivo(usuario.isActivo());

            // Solo actualizar password si se proporciona uno nuevo
            if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
                usr.setPassword(passwordEncoder.encode(usuario.getPassword()));
            }

            return usuarioRepository.save(usr);
        }
        return null;
    }

    public void eliminarUsuario(String id) {
        usuarioRepository.deleteById(id);
    }

    public void actualizarUltimoAcceso(String username) {
        Optional<Usuario> usuario = usuarioRepository.findByUsername(username);
        if (usuario.isPresent()) {
            Usuario usr = usuario.get();
            usr.setUltimoAcceso(LocalDateTime.now());
            usuarioRepository.save(usr);
        }
    }

    public boolean existeUsername(String username) {
        return usuarioRepository.existsByUsername(username);
    }

    public boolean existeEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }
}