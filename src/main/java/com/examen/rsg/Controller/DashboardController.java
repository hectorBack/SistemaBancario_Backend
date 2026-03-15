package com.examen.rsg.Controller;

import com.examen.rsg.DTO.DashboardResponseDTO;
import com.examen.rsg.DTO.DashboardStatsDTO;
import com.examen.rsg.Services.CuentaService;
import com.examen.rsg.Services.DashboardService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@AllArgsConstructor
public class DashboardController {

    private final CuentaService cuentaService;

    private final DashboardService dashboardService;

    @GetMapping("/{usuarioId}")
    public ResponseEntity<DashboardResponseDTO> obtenerDashboard(@PathVariable Long usuarioId) {
        DashboardResponseDTO dashboard = new DashboardResponseDTO();

        dashboard.setNombreUsuario(cuentaService.obtenerNombreUsuario(usuarioId));
        dashboard.setCuentas(cuentaService.obtenerResumenCuentas(usuarioId));
        dashboard.setGastosPrincipales(cuentaService.obtenerGastosPrincipales(usuarioId));
        dashboard.setHistorialGrafico(cuentaService.obtenerDatosGrafico(usuarioId));

        return ResponseEntity.ok(dashboard);
    }

    @GetMapping("/stats/{usuarioId}")
    public ResponseEntity<DashboardStatsDTO> getStats(@PathVariable Long usuarioId) {

        DashboardStatsDTO stats = dashboardService.obtenerEstadisticasUsuario(usuarioId);
        return ResponseEntity.ok(stats);
    }
}
