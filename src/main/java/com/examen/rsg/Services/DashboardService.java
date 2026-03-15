package com.examen.rsg.Services;

import com.examen.rsg.DTO.DashboardStatsDTO;

public interface DashboardService {

    DashboardStatsDTO obtenerEstadisticasUsuario(Long usuarioId);
}
