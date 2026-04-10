package Preparcial.Dosw.SportLife.core.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Payment {
    private String id;
    private MetodoPago metodoPago;
    private PaymentStatus estado;
    private String transaccionId;
    private LocalDateTime fecha;
}