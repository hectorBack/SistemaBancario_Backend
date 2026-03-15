package com.examen.rsg.Controller;

import com.examen.rsg.DTO.TransferenciaRequestDTO;
import com.examen.rsg.DTO.TransferenciaResponseDTO;
import com.examen.rsg.Services.TransferenciaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transferencias")
@AllArgsConstructor
public class TransferenciaController {

    private final TransferenciaService transferenciaService;

    @PostMapping
    public ResponseEntity<TransferenciaResponseDTO> realizarTransferencia(
            @Valid @RequestBody TransferenciaRequestDTO request) {
        // La validación @Valid asegura que el monto sea < 100,000
        return ResponseEntity.ok(transferenciaService.realizarTransferencia(request));
    }
}
