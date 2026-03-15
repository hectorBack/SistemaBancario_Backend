package com.examen.rsg.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CuentaResponseDTO {

    private Long id;
    private String numeroCuenta;
    private BigDecimal saldo;
    private String moneda;
    private LocalDateTime fechaUltimaTransferencia;
}
