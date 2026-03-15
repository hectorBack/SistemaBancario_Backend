package com.examen.rsg.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class GrupoOrigenDTO {
    private String numeroCuentaOrigen;
    private BigDecimal totalEgresos;
    private Long cantidadOperaciones;
    private String ultimaCuentaDestino;
}
