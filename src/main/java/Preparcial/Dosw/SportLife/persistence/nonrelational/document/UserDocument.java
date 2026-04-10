package Preparcial.Dosw.SportLife.persistence.nonrelational.document;

import Preparcial.Dosw.SportLife.core.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDocument {

    @Id
    private String id;
    private String nombre;

    @Indexed(unique = true)
    private String correo;

    private String password;
    private Role rol;
    private Boolean activo;
    private LocalDateTime createdAt;
}