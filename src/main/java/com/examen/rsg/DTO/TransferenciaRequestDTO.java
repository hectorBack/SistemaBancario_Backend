package com.examen.rsg.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferenciaRequestDTO {

    @NotNull(message = "Debe seleccionar una cuenta de origen")
    private Long cuentaOrigenId;

    @NotBlank(message = "La cuenta de destino es obligatoria")
    @Size(min = 8, max = 8, message = "La cuenta de destino debe ser de 8 caracteres")
    private String cuentaDestino;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0")
    @DecimalMax(value = "99999.99", message = "La cantidad debe ser inferior a 100,000")
    private BigDecimal monto;

    private String concepto;
}
