package com.examen.rsg.Services;

import com.examen.rsg.DTO.CuentaResponseDTO;
import com.examen.rsg.DTO.GastoPrincipalDTO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface CuentaService {

    // Para mostrar el nombre del usuario en el saludo
    String obtenerNombreUsuario(Long usuarioId);

    // Para la tabla "Saldo Actual"
    List<CuentaResponseDTO> obtenerResumenCuentas(Long usuarioId);

    // Para la sección "Gastos principales" (Top 3)
    List<GastoPrincipalDTO> obtenerGastosPrincipales(Long usuarioId);

    // Para el gráfico circular "Historial de transacciones"
    Map<String, BigDecimal> obtenerDatosGrafico(Long usuarioId);
}
