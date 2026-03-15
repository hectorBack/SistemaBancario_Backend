package com.examen.rsg.Services.Impl;

import com.examen.rsg.DTO.TransferenciaRequestDTO;
import com.examen.rsg.DTO.TransferenciaResponseDTO;
import com.examen.rsg.Model.Cuenta;
import com.examen.rsg.Model.Transferencia;
import com.examen.rsg.Repository.CuentaRepository;
import com.examen.rsg.Repository.TransferenciaRepository;
import com.examen.rsg.Services.TransferenciaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@Service
public class TransferenciaServiceImpl implements TransferenciaService {

    private final CuentaRepository cuentaRepository;

    private final TransferenciaRepository transferenciaRepository;

    @Override
    @Transactional(rollbackFor = Exception.class) // Importante para que si algo falla, no se reste el dinero
    public TransferenciaResponseDTO realizarTransferencia(TransferenciaRequestDTO request) {
        // 1. Validaciones (se mantienen igual para asegurar que hay fondos)
        Cuenta origen = cuentaRepository.findById(request.getCuentaOrigenId())
                .orElseThrow(() -> new RuntimeException("Cuenta de origen no encontrada"));

        Cuenta destino = cuentaRepository.findByNumeroCuenta(request.getCuentaDestino())
                .orElseThrow(() -> new RuntimeException("La cuenta de destino no existe"));

        if (origen.getSaldo().compareTo(request.getMonto()) < 0) {
            throw new RuntimeException("Saldo insuficiente");
        }

        // 2. ACTUALIZACIÓN DIRECTA EN BD
        cuentaRepository.restarSaldo(origen.getId(), request.getMonto());
        cuentaRepository.sumarSaldo(destino.getNumeroCuenta(), request.getMonto());

        // 3. Registrar la transferencia para el historial
        Transferencia t = new Transferencia();
        t.setCuentaOrigen(origen);
        t.setCuentaDestino(destino);
        t.setMonto(request.getMonto());
        t.setFechaTransferencia(LocalDateTime.now());
        t.setConcepto(request.getConcepto());

        Transferencia guardada = transferenciaRepository.save(t);

        // Calculamos el nuevo saldo solo para la respuesta del JSON
        BigDecimal nuevoSaldoParaRespuesta = origen.getSaldo().subtract(request.getMonto());
        return mapearAResponse(guardada, nuevoSaldoParaRespuesta);
    }

    private TransferenciaResponseDTO mapearAResponse(Transferencia transferencia, BigDecimal nuevoSaldo) {
        TransferenciaResponseDTO response = new TransferenciaResponseDTO();

        response.setId(transferencia.getId());
        response.setCuentaOrigenNum(transferencia.getCuentaOrigen().getNumeroCuenta());
        // Obtenemos el número (String) desde el objeto Cuenta de destino
        response.setCuentaDestino(transferencia.getCuentaDestino().getNumeroCuenta());
        response.setMonto(transferencia.getMonto());
        response.setFecha(transferencia.getFechaTransferencia());
        response.setNuevoSaldoOrigen(nuevoSaldo);
        response.setMensaje("Transferencia realizada con éxito");

        return response;
    }
}
