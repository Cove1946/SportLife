package Preparcial.Dosw.SportLife.persistence.relational.entity;

import Preparcial.Dosw.SportLife.core.model.MetodoPago;
import Preparcial.Dosw.SportLife.core.model.PaymentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEmbeddable {

    private String id;

    @Enumerated(EnumType.STRING)
    private MetodoPago metodoPago;

    @Enumerated(EnumType.STRING)
    private PaymentStatus estado;

    private String transaccionId;

    @Column(name = "payment_fecha")
    private LocalDateTime fecha;
}