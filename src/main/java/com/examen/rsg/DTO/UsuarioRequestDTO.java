package com.examen.rsg.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UsuarioRequestDTO {

    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 8, max = 20, message = "Debe tener entre 8 y 20 caracteres")
    @Pattern(regexp = "^[a-zA-Z0-9*/@#\\-_]+$",
            message = "Solo se permiten letras, números y los caracteres: */@#-_")
    private String nombreUsuario; //

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, max = 20, message = "Debe tener entre 8 y 20 caracteres")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=*]).*$",
            message = "Debe incluir al menos una mayúscula, una minúscula y un carácter especial")
    private String contrasena; // [cite: 23]

    @NotBlank(message = "El nombre completo es obligatorio")
    private String nombreCompleto;
}
