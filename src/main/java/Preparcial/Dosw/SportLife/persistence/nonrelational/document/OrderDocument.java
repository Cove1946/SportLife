package Preparcial.Dosw.SportLife.persistence.nonrelational.document;

import Preparcial.Dosw.SportLife.core.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDocument {

    @Id
    private String id;

    @Indexed
    private String userId;

    private String cartId;
    private List<OrderItemEmbedded> items;
    private BigDecimal total;
    private OrderStatus estado;
    private PaymentEmbedded payment;
    private LocalDateTime createdAt;
}