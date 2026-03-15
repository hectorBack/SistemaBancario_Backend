package com.examen.rsg;

import com.examen.rsg.Model.Cuenta;
import com.examen.rsg.Model.Transferencia;
import com.examen.rsg.Model.Usuario;
import com.examen.rsg.Repository.CuentaRepository;
import com.examen.rsg.Repository.TransferenciaRepository;
import com.examen.rsg.Repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final CuentaRepository cuentaRepository;
    private final TransferenciaRepository transferenciaRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (usuarioRepository.count() > 0) return; // Evita duplicar datos si ya existen

        // 1. USUARIO Y CUENTAS DE ORIGEN
        Usuario hector = new Usuario();
        hector.setNombreCompleto("Héctor Salvador Servín");
        hector.setNombreUsuario("hectordev");
        hector.setContrasena(passwordEncoder.encode("Admin123*"));
        usuarioRepository.save(hector);

        Cuenta cuentaMxH = new Cuenta();
        cuentaMxH.setNumeroCuenta("88223344");
        cuentaMxH.setSaldo(new BigDecimal("45250.50"));
        cuentaMxH.setMoneda("MXN");
        cuentaMxH.setUsuario(hector);
        cuentaRepository.save(cuentaMxH);

        // 2. CREACIÓN DE CUENTAS DESTINO (Para que la relación sea válida)
        // Estas cuentas pueden no tener usuario (simulando que son de otro banco)
        Cuenta cuentaDestino1 = new Cuenta();
        cuentaDestino1.setNumeroCuenta("99001122");
        cuentaDestino1.setSaldo(BigDecimal.ZERO);
        cuentaDestino1.setMoneda("MXN");
        cuentaRepository.save(cuentaDestino1);

        Cuenta cuentaDestino2 = new Cuenta();
        cuentaDestino2.setNumeroCuenta("44556677");
        cuentaDestino2.setSaldo(BigDecimal.ZERO);
        cuentaDestino2.setMoneda("MXN");
        cuentaRepository.save(cuentaDestino2);

        // 3. TRANSFERENCIAS
        Transferencia t1 = new Transferencia();
        t1.setMonto(new BigDecimal("2500.00"));
        t1.setConcepto("Pago de Renta");
        t1.setFechaTransferencia(LocalDateTime.now().minusDays(2));
        t1.setCuentaOrigen(cuentaMxH);
        t1.setCuentaDestino(cuentaDestino1);

        Transferencia t2 = new Transferencia();
        t2.setMonto(new BigDecimal("850.00"));
        t2.setConcepto("Suscripción Software");
        t2.setFechaTransferencia(LocalDateTime.now().minusDays(1));
        t2.setCuentaOrigen(cuentaMxH);
        t2.setCuentaDestino(cuentaDestino2);

        transferenciaRepository.saveAll(Arrays.asList(t1, t2));

        // 4. SEGUNDO USUARIO: Técnico Evaluador
        Usuario evaluador = new Usuario();
        evaluador.setNombreCompleto("Evaluador Técnico RSG");
        evaluador.setNombreUsuario("tecnicoRSG");
        evaluador.setContrasena(passwordEncoder.encode("Rsg2026*"));
        usuarioRepository.save(evaluador);

        // Cuenta en MXN para el evaluador
        Cuenta cuentaEvaluador = new Cuenta();
        cuentaEvaluador.setNumeroCuenta("55667788");
        cuentaEvaluador.setSaldo(new BigDecimal("12800.00"));
        cuentaEvaluador.setMoneda("MXN");
        cuentaEvaluador.setUsuario(evaluador);
        cuentaRepository.save(cuentaEvaluador);

        // Una transferencia inicial para el evaluador hacia la cuenta de Héctor
        Transferencia t3 = new Transferencia();
        t3.setMonto(new BigDecimal("500.00"));
        t3.setConcepto("Prueba de Sistema");
        t3.setFechaTransferencia(LocalDateTime.now().minusHours(5));
        t3.setCuentaOrigen(cuentaEvaluador);
        t3.setCuentaDestino(cuentaMxH);

        transferenciaRepository.save(t3);

        System.out.println(">> Datos cargados con relaciones @ManyToOne exitosas.");

    }
}
