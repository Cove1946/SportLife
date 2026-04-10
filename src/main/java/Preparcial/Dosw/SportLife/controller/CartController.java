package Preparcial.Dosw.SportLife.controller;

import Preparcial.Dosw.SportLife.controller.dto.CartDTO;
import Preparcial.Dosw.SportLife.controller.dto.CartItemDTO;
import Preparcial.Dosw.SportLife.core.services.CartService;
import Preparcial.Dosw.SportLife.core.utils.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
@RequiredArgsConstructor
@Tag(name = "Carrito", description = "Gestión del carrito de compras")
public class CartController {

    private final CartService cartService;
    private final JwtUtil jwtUtil;

    @PostMapping("/items")
    @Operation(summary = "F07 - Agregar producto al carrito")
    public ResponseEntity<CartDTO> addItem(@RequestHeader("Authorization") String authHeader,
                                           @Valid @RequestBody CartItemDTO dto) {
        String userId = extractUserId(authHeader);
        return ResponseEntity.ok(cartService.addItem(userId, dto));
    }

    @PutMapping("/items")
    @Operation(summary = "F07 - Actualizar cantidad de producto en carrito")
    public ResponseEntity<CartDTO> updateItem(@RequestHeader("Authorization") String authHeader,
                                              @Valid @RequestBody CartItemDTO dto) {
        String userId = extractUserId(authHeader);
        return ResponseEntity.ok(cartService.updateItem(userId, dto));
    }

    @DeleteMapping("/items/{productoId}")
    @Operation(summary = "F07 - Eliminar producto del carrito")
    public ResponseEntity<CartDTO> removeItem(@RequestHeader("Authorization") String authHeader,
                                              @PathVariable String productoId) {
        String userId = extractUserId(authHeader);
        return ResponseEntity.ok(cartService.removeItem(userId, productoId));
    }

    @GetMapping
    @Operation(summary = "F09 - Resumen del carrito")
    public ResponseEntity<CartDTO> getCart(@RequestHeader("Authorization") String authHeader) {
        String userId = extractUserId(authHeader);
        return ResponseEntity.ok(cartService.getCart(userId));
    }

    private String extractUserId(String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        return jwtUtil.extractUserId(token);
    }
}