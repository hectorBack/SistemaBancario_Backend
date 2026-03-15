package com.examen.rsg.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransferenciaResponseDTO {

    private Long id;
    private String cuentaOrigenNum;
    private String cuentaDestino;
    private BigDecimal monto;
    private LocalDateTime fecha;
    private String mensaje; // Ej: "Transferencia exitosa"
    private BigDecimal nuevoSaldoOrigen;
}
