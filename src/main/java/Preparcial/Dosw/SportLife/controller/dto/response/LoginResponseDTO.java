package Preparcial.Dosw.SportLife.controller.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDTO {
    private String token;
    private String tipo;
    private String expiracion;
    private String userId;
    private String nombre;
    private String rol;
}