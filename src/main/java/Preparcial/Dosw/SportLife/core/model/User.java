package Preparcial.Dosw.SportLife.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private String id;
    private String nombre;
    private String correo;
    private String password;
    private Role rol;
    private Boolean activo;
    private LocalDateTime createdAt;
}