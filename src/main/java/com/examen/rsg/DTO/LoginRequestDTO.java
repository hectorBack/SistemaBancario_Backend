package com.examen.rsg.DTO;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Data
public class LoginRequestDTO {

    @NotBlank(message = "El usuario es obligatorio")
    @Size(min = 8, max = 20, message = "El usuario debe tener entre 8 y 20 caracteres")
    @Pattern(regexp = "^[a-zA-Z0-9*/@#\\-_]+$",
            message = "Solo se permiten letras, números y los caracteres: */@#-_")
    private String username;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8, max = 20, message = "La contraseña debe tener entre 8 y 20 caracteres")
    // Validación de complejidad
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=*]).*$",
            message = "Debe incluir mayúscula, minúscula y un carácter especial")
    private String password;

}
