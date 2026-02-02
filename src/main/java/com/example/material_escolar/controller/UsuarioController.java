package com.example.material_escolar.controller;

import com.example.material_escolar.business.UsuarioService;
import com.example.material_escolar.dto.UsuarioDto;
import com.example.material_escolar.infrastructure.entity.Usuario;
import com.example.material_escolar.infrastructure.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping("/usuarios")
@RestController
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService,
                             UsuarioRepository usuarioRepository) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<Usuario> cadastrar (@RequestBody @Valid UsuarioDto dto) {
        Usuario usuarioSalvo = usuarioService.CadastroUsuario(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioSalvo);
    }


    @PostMapping("/login")
    public ResponseEntity<Usuario> login(@RequestBody @Valid UsuarioDto dto){
        Usuario usuario = usuarioService.LoginUsuario(dto.email(), dto.senha());

        return ResponseEntity.ok(usuario);


    }
}

