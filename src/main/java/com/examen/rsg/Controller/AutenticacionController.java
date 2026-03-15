package com.examen.rsg.Controller;

import com.examen.rsg.Config.JwtUtils;
import com.examen.rsg.DTO.JwtResponseDTO;
import com.examen.rsg.DTO.LoginRequestDTO;
import com.examen.rsg.DTO.UsuarioRequestDTO;
import com.examen.rsg.DTO.UsuarioResponseDTO;
import com.examen.rsg.Services.UsuarioService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AutenticacionController {

    private final UsuarioService usuarioService;

    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        // 1. Validar credenciales
        UsuarioResponseDTO usuario = usuarioService.validarCredenciales(
                loginRequest.getUsername(),
                loginRequest.getPassword()
        );

        // 2. Generar Token
        String token = jwtUtils.generarToken(usuario.getNombreUsuario());

        // 3. Retornar Token + Datos del usuario
        return ResponseEntity.ok(new JwtResponseDTO(token, usuario.getNombreUsuario(), usuario.getId()));
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponseDTO> registrar(@Valid @RequestBody UsuarioRequestDTO dto) {
        return ResponseEntity.ok(usuarioService.registrarUsuario(dto));
    }

}
