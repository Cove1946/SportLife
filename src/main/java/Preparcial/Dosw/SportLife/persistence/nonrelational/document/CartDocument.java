package Preparcial.Dosw.SportLife.persistence.nonrelational.document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "carts")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartDocument {

    @Id
    private String id;

    @Indexed(unique = true)
    private String userId;

    private List<CartItemEmbedded> items;
    private BigDecimal total;
    private LocalDateTime updatedAt;
}