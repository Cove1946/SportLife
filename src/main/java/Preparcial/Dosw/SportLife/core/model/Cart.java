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
public class Cart {
    private String id;
    private String userId;
    private List<CartItem> items;
    private BigDecimal total;
    private LocalDateTime updatedAt;
}