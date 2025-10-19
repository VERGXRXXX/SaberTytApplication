package com.saber.tyt.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.saber.tyt.model.Role;
import com.saber.tyt.model.Usuario;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByUsername(String username);

    Optional<Usuario> findByEmail(String email);

    List<Usuario> findByRole(Role role);

    List<Usuario> findByActivo(boolean activo);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}