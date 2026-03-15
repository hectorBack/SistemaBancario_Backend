package com.examen.rsg.Repository;

import com.examen.rsg.DTO.GrupoDestinoDTO;
import com.examen.rsg.DTO.GrupoOrigenDTO;
import com.examen.rsg.Model.Cuenta;
import com.examen.rsg.Model.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransferenciaRepository extends JpaRepository<Transferencia, Long> {

    // Para la sección "Gastos principales" (Top 3)
    List<Transferencia> findTop3ByCuentaOrigenUsuarioIdOrderByMontoDesc(Long usuarioId);

    @Query("SELECT t.concepto, t.cuentaOrigen.numeroCuenta, SUM(t.monto) " +
            "FROM Transferencia t " +
            "WHERE t.cuentaOrigen.usuario.id = :usuarioId " +
            "GROUP BY t.concepto, t.cuentaOrigen.numeroCuenta")
    List<Object[]> sumMontosPorConceptoYCuenta(@Param("usuarioId") Long usuarioId);

    // Consulta para el Gráfico Circular: Suma de montos agrupados por cuenta destino
    @Query("SELECT new com.examen.rsg.DTO.GrupoDestinoDTO(" +
            "CONCAT(UPPER(COALESCE(t.concepto, 'OTROS')), ' (CTA: ', t.cuentaDestino.numeroCuenta, ')'), " +
            "SUM(t.monto)) " +
            "FROM Transferencia t " +
            "WHERE t.cuentaOrigen.usuario.id = :usuarioId " +
            "GROUP BY t.concepto, t.cuentaDestino.numeroCuenta")
    List<GrupoDestinoDTO> findTotalPorDestino(@Param("usuarioId") Long usuarioId);

    // Consulta para la Tabla: Resumen de egresos por cuenta propia
    @Query("SELECT new com.examen.rsg.DTO.GrupoOrigenDTO(" +
            "t.cuentaOrigen.numeroCuenta, " +
            "SUM(t.monto), " +
            "COUNT(t), " +
            "MAX(t.cuentaDestino.numeroCuenta)) " +
            "FROM Transferencia t " +
            "WHERE t.cuentaOrigen.usuario.id = :usuarioId " +
            "GROUP BY t.cuentaOrigen.numeroCuenta")
    List<GrupoOrigenDTO> findResumenPorOrigen(@Param("usuarioId") Long usuarioId);

    // Este método busca la última transferencia basada en la cuenta de origen
    Optional<Transferencia> findTopByCuentaOrigenOrderByFechaTransferenciaDesc(Cuenta cuentaOrigen);
}
