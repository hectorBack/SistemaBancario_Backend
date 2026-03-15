package com.examen.rsg.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class GrupoDestinoDTO {
    private String cuentaDestino;
    private BigDecimal totalMonto;
}
