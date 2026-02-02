package com.example.material_escolar.dto;

import java.math.BigDecimal;

public record ItemEscolarResponseDto(

        Integer id,
        String material,
        Integer quantidade,
        BigDecimal preco,
        Boolean comprado,
        BigDecimal valorTotal

) { }




