package com.examen.rsg.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class DashboardResponseDTO {

    private String nombreUsuario;
    private List<CuentaResponseDTO> cuentas;
    private List<GastoPrincipalDTO> gastosPrincipales;
    private Map<String, BigDecimal> historialGrafico;
}
