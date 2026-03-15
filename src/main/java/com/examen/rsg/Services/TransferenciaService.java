package com.examen.rsg.Services;

import com.examen.rsg.DTO.TransferenciaRequestDTO;
import com.examen.rsg.DTO.TransferenciaResponseDTO;

public interface TransferenciaService {

    TransferenciaResponseDTO realizarTransferencia(TransferenciaRequestDTO request);
}
