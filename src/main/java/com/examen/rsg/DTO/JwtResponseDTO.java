package com.examen.rsg.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class JwtResponseDTO {
    private String token;
    private String username;
    private Long id;
    private String type = "Bearer";


    public JwtResponseDTO(String token, String username, Long id) {
        this.token = token;
        this.username = username;
        this.id = id;
        // 'type' ya tiene "Bearer" por defecto
    }
}
