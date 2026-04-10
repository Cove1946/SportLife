package Preparcial.Dosw.SportLife.persistence.nonrelational.document;

import Preparcial.Dosw.SportLife.core.model.Categoria;
import Preparcial.Dosw.SportLife.core.model.EstadoProducto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "products")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDocument {

    @Id
    private String id;
    private String nombre;
    private String descripcion;
    private Categoria categoria;
    private BigDecimal precio;
    private Integer stock;
    private List<String> imagenes;
    private EstadoProducto estado;
    private LocalDateTime createdAt;
}