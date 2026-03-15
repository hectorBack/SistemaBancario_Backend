package com.examen.rsg.Services;

import com.examen.rsg.DTO.UsuarioRequestDTO;
import com.examen.rsg.DTO.UsuarioResponseDTO;

public interface UsuarioService {

    UsuarioResponseDTO registrarUsuario(UsuarioRequestDTO usuarioDTO);
    UsuarioResponseDTO buscarPorNombreUsuario(String nombreUsuario);
    // Método para validar el login
    UsuarioResponseDTO validarCredenciales(String username, String password);
}
