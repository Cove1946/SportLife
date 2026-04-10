package Preparcial.Dosw.SportLife.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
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