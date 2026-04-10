package Preparcial.Dosw.SportLife.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {
    private String id;
    private String userId;
    private List<OrderItemDTO> items;
    private BigDecimal total;
    private String estado;
    private String transaccionId;
    private LocalDateTime createdAt;
}