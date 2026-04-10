package Preparcial.Dosw.SportLife.persistence.nonrelational.document;

import Preparcial.Dosw.SportLife.core.model.MetodoPago;
import Preparcial.Dosw.SportLife.core.model.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEmbedded {
    private String id;
    private MetodoPago metodoPago;
    private PaymentStatus estado;
    private String transaccionId;
    private LocalDateTime fecha;
}