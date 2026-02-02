package com.example.material_escolar.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public record UsuarioDto(

        @Email(message = "Formato de email inválido")
        @NotBlank(message = "o email não pode estar em branco")
        String email,

        @Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres")
        @NotBlank(message = "o nome não pode estar em branco")
        String senha,

        @NotBlank(message = "o nome não pode estar em branco")
        String nome
) {
}




