package com.example.material_escolar.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ItemEscolarDto(

        @NotBlank (message = "O nome é obrigatório")
        String material,

        @NotNull (message = "Você deve informar a quantidade de material comprado")
        Integer quantidade,

        @NotNull (message = "Informe o preço do material comprado")
        BigDecimal preco,

        Boolean comprado

) { }








//public record UsuarioDto(
//
//        @NotBlank(message = "O nome é obrigatório")
//        String nome,
//
//        @NotBlank(message = "O email é obrigatório")
//        @Email(message = "Formato de email inválido")
//        String email,
//
//        @NotBlank(message = "O telefone é obrigatório")
//        @Size(min = 11, max = 11, message = "O telefone deve ter exatamente 11 dígitos")
//        String telefone
//){}
//
