package com.examen.rsg.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class DashboardStatsDTO {
    private List<GrupoDestinoDTO> transaccionesPorDestino; // Para el Gráfico Circular
    private List<GrupoOrigenDTO> transaccionesPorOrigen;   // Para la Tabla
}
