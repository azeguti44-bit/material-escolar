package com.example.material_escolar.business;

import com.example.material_escolar.dto.UsuarioDto;
import com.example.material_escolar.infrastructure.entity.Usuario;
import com.example.material_escolar.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor // Lombok para injetar o repository automaticamente
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Usuario CadastroUsuario(UsuarioDto dto) {

        if (repository.existsByEmail(dto.email())){
            throw new RuntimeException("Esse email já está cadastradp");
        }

        String senhaCriptografada = passwordEncoder.encode(dto.senha());

        Usuario usuario = Usuario.builder()
                .nome(dto.nome())
                .email(dto.email())
                .senha(senhaCriptografada)
                .build();

        return repository.save(usuario);
    }

    @Transactional(readOnly = true)
    public Usuario LoginUsuario (String email, String senhaPura){
        Usuario usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));

        if (!passwordEncoder.matches(senhaPura, usuario.getSenha())){
            throw new RuntimeException("Senha incorreta!");
        }

        return usuario;
    }

}


