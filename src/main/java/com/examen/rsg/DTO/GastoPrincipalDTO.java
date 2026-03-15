package com.examen.rsg.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GastoPrincipalDTO {

    private String concepto;
    private BigDecimal monto;
    private LocalDateTime fecha;

}
