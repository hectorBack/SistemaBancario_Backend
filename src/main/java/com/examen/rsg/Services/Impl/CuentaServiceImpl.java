package com.examen.rsg.Services.Impl;

import com.examen.rsg.DTO.CuentaResponseDTO;
import com.examen.rsg.DTO.GastoPrincipalDTO;
import com.examen.rsg.Model.Usuario;
import com.examen.rsg.Repository.CuentaRepository;
import com.examen.rsg.Repository.TransferenciaRepository;
import com.examen.rsg.Repository.UsuarioRepository;
import com.examen.rsg.Services.CuentaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository cuentaRepository;

    private final TransferenciaRepository transferenciaRepository;

    private final UsuarioRepository usuarioRepository;

    @Override
    public String obtenerNombreUsuario(Long usuarioId) {
        return usuarioRepository.findById(usuarioId)
                .map(Usuario::getNombreCompleto)
                .orElse("Usuario");
    }

    @Override
    public List<CuentaResponseDTO> obtenerResumenCuentas(Long usuarioId) {
        return cuentaRepository.findByUsuarioId(usuarioId).stream()
                .map(cuenta -> {
                    CuentaResponseDTO dto = new CuentaResponseDTO();
                    dto.setId(cuenta.getId());
                    dto.setNumeroCuenta(cuenta.getNumeroCuenta());
                    dto.setSaldo(cuenta.getSaldo());
                    dto.setMoneda(cuenta.getMoneda());

                    // Buscamos la fecha de la ultima transferencia
                    transferenciaRepository.findTopByCuentaOrigenOrderByFechaTransferenciaDesc(cuenta)
                            .ifPresent(t -> dto.setFechaUltimaTransferencia(t.getFechaTransferencia()));

                    return dto;
                }).collect(Collectors.toList());
    }

    @Override
    public List<GastoPrincipalDTO> obtenerGastosPrincipales(Long usuarioId) {
        // Mostrar los 3 gastos principales
        return transferenciaRepository.findTop3ByCuentaOrigenUsuarioIdOrderByMontoDesc(usuarioId).stream()
                .map(t -> new GastoPrincipalDTO(
                        t.getConcepto(),
                        t.getMonto(),
                        t.getFechaTransferencia()))
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, BigDecimal> obtenerDatosGrafico(Long usuarioId) {
        // query para traer: [concepto, numero_cuenta, monto]
        List<Object[]> resultados = transferenciaRepository.sumMontosPorConceptoYCuenta(usuarioId);
        Map<String, BigDecimal> datosGrafico = new HashMap<>();

        for (Object[] fila : resultados) {
            String concepto = (String) fila[0];
            String numeroCuenta = (String) fila[1];
            BigDecimal total = (BigDecimal) fila[2];

            // Creamos una etiqueta clara: "PAGO RENTA (CTA: 88223344)"
            String etiqueta = String.format("%s (CTA: %s)",
                    (concepto != null ? concepto.toUpperCase() : "OTROS"),
                    numeroCuenta);

            datosGrafico.put(etiqueta, total);
        }
        return datosGrafico;
    }
}
