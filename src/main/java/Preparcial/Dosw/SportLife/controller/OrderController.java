package Preparcial.Dosw.SportLife.controller;

import Preparcial.Dosw.SportLife.controller.dto.OrderDTO;
import Preparcial.Dosw.SportLife.controller.dto.request.PaymentRequestDTO;
import Preparcial.Dosw.SportLife.core.services.OrderService;
import Preparcial.Dosw.SportLife.core.utils.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ordenes")
@RequiredArgsConstructor
@Tag(name = "Órdenes", description = "Proceso de pago y gestión de órdenes")
public class OrderController {

    private final OrderService orderService;
    private final JwtUtil jwtUtil;

    @PostMapping("/pago")
    @Operation(summary = "F10/F11 - Iniciar proceso de pago y generar orden")
    public ResponseEntity<OrderDTO> processPayment(@RequestHeader("Authorization") String authHeader,
                                                   @Valid @RequestBody PaymentRequestDTO dto) {
        String userId = extractUserId(authHeader);
        return ResponseEntity.ok(orderService.processPayment(userId, dto));
    }

    @PatchMapping("/{orderId}/pago/aprobar")
    @Operation(summary = "F12 - Confirmar pago aprobado")
    public ResponseEntity<OrderDTO> approvePayment(@PathVariable String orderId,
                                                   @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(orderService.confirmPayment(
                orderId,
                body.get("estado_pago"),
                body.get("referencia_pago")
        ));
    }

    @PatchMapping("/{orderId}/pago/rechazar")
    @Operation(summary = "F13 - Registrar pago rechazado")
    public ResponseEntity<OrderDTO> rejectPayment(@PathVariable String orderId,
                                                  @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(orderService.rejectPayment(
                orderId,
                body.get("estado_pago"),
                body.get("motivo_rechazo")
        ));
    }

    @GetMapping("/{orderId}/transaccion")
    @Operation(summary = "F14 - Obtener identificador de transacción")
    public ResponseEntity<OrderDTO> getTransaction(@RequestHeader("Authorization") String authHeader,
                                                   @PathVariable String orderId) {
        String userId = extractUserId(authHeader);
        return ResponseEntity.ok(orderService.getTransaction(orderId, userId));
    }

    private String extractUserId(String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        return jwtUtil.extractUserId(token);
    }
}