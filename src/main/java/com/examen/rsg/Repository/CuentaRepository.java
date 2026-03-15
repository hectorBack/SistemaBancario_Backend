package com.examen.rsg.Repository;

import com.examen.rsg.Model.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface CuentaRepository extends JpaRepository<Cuenta, Long> {
    List<Cuenta> findByUsuarioId(Long usuarioId);
    Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);

    // RESTAR SALDO
    @Modifying
    @Query("UPDATE Cuenta c SET c.saldo = c.saldo - :monto WHERE c.id = :id")
    void restarSaldo(@Param("id") Long id, @Param("monto") BigDecimal monto);

    // SUMAR SALDO
    @Modifying
    @Query("UPDATE Cuenta c SET c.saldo = c.saldo + :monto WHERE c.numeroCuenta = :numeroDestino")
    void sumarSaldo(@Param("numeroDestino") String numeroDestino, @Param("monto") BigDecimal monto);
}
