package com.examen.rsg.Services.Impl;

import com.examen.rsg.DTO.DashboardStatsDTO;
import com.examen.rsg.DTO.GrupoDestinoDTO;
import com.examen.rsg.DTO.GrupoOrigenDTO;
import com.examen.rsg.Repository.TransferenciaRepository;
import com.examen.rsg.Services.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final TransferenciaRepository transferenciaRepository;

    @Override
    public DashboardStatsDTO obtenerEstadisticasUsuario(Long usuarioId) {
        List<GrupoDestinoDTO> porDestino = transferenciaRepository.findTotalPorDestino(usuarioId);
        List<GrupoOrigenDTO> porOrigen = transferenciaRepository.findResumenPorOrigen(usuarioId);

        return new DashboardStatsDTO(porDestino, porOrigen);
    }
}
