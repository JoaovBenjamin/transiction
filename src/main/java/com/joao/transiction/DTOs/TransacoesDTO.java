package com.joao.transiction.DTOs;

import java.math.BigDecimal;

public record TransacoesDTO(
        BigDecimal valor,
        Long pagador,
        Long recebedor
) {
}
