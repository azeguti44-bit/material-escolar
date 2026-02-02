package com.example.material_escolar.infrastructure.repository;


import com.example.material_escolar.infrastructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);

    // Útil para verificar se o email já está cadastrado antes de salvar
    boolean existsByEmail(String email);


}

