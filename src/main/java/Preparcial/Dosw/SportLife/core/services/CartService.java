package Preparcial.Dosw.SportLife.core.services;

import Preparcial.Dosw.SportLife.controller.dto.CartDTO;
import Preparcial.Dosw.SportLife.controller.dto.CartItemDTO;
import Preparcial.Dosw.SportLife.controller.handlers.BusinessException;
import Preparcial.Dosw.SportLife.controller.handlers.ConflictException;
import Preparcial.Dosw.SportLife.controller.handlers.ResourceNotFoundException;
import Preparcial.Dosw.SportLife.controller.mapper.CartMapper;
import Preparcial.Dosw.SportLife.core.model.Cart;
import Preparcial.Dosw.SportLife.core.model.CartItem;
import Preparcial.Dosw.SportLife.core.model.EstadoProducto;
import Preparcial.Dosw.SportLife.core.model.Product;
import Preparcial.Dosw.SportLife.persistence.CartRepository;
import Preparcial.Dosw.SportLife.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartService{

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final CartMapper cartMapper;

    public CartDTO addItem(String userId, CartItemDTO itemDto) {
        Product product = validateProductForCart(itemDto.getProductId(), itemDto.getCantidad());
        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> createEmptyCart(userId));

        boolean exists = cart.getItems().stream()
                .anyMatch(i -> i.getProductId().equals(itemDto.getProductId()));
        if (exists) {
            throw new ConflictException("El producto ya está en el carrito. Use PUT para actualizar la cantidad.");
        }

        CartItem item = buildCartItem(product, itemDto.getCantidad());
        cart.getItems().add(item);
        recalculateTotal(cart);
        cart.setUpdatedAt(LocalDateTime.now());
        return cartMapper.toDTO(cartRepository.save(cart));
    }

    public CartDTO updateItem(String userId, CartItemDTO itemDto) {
        Product product = validateProductForCart(itemDto.getProductId(), itemDto.getCantidad());
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("El carrito no existe"));

        cart.getItems().stream()
                .filter(i -> i.getProductId().equals(itemDto.getProductId()))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("El producto no está en el carrito"));

        cart.getItems().removeIf(i -> i.getProductId().equals(itemDto.getProductId()));
        cart.getItems().add(buildCartItem(product, itemDto.getCantidad()));
        recalculateTotal(cart);
        cart.setUpdatedAt(LocalDateTime.now());
        return cartMapper.toDTO(cartRepository.save(cart));
    }

    public CartDTO removeItem(String userId, String productId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("El carrito no existe"));
        cart.getItems().removeIf(i -> i.getProductId().equals(productId));
        recalculateTotal(cart);
        cart.setUpdatedAt(LocalDateTime.now());
        return cartMapper.toDTO(cartRepository.save(cart));
    }

    public CartDTO getCart(String userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> createEmptyCart(userId));
        return cartMapper.toDTO(cart);
    }



    private Product validateProductForCart(String productId, int cantidad) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("El producto especificado no existe"));
        if (product.getEstado() != EstadoProducto.ACTIVO) {
            throw new BusinessException("El producto no está disponible", HttpStatus.BAD_REQUEST);
        }
        if (product.getStock() < cantidad) {
            throw new ConflictException("No hay suficiente stock disponible");
        }
        return product;
    }

    private CartItem buildCartItem(Product product, int cantidad) {
        CartItem item = new CartItem();
        item.setId(UUID.randomUUID().toString());
        item.setProductId(product.getId());
        item.setNombreProducto(product.getNombre());
        item.setCantidad(cantidad);
        item.setPrecioUnitario(product.getPrecio());
        item.setSubtotal(product.getPrecio().multiply(BigDecimal.valueOf(cantidad)));
        return item;
    }

    private Cart createEmptyCart(String userId) {
        Cart cart = new Cart();
        cart.setId(UUID.randomUUID().toString());
        cart.setUserId(userId);
        cart.setItems(new ArrayList<>());
        cart.setTotal(BigDecimal.ZERO);
        cart.setUpdatedAt(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    private void recalculateTotal(Cart cart) {
        BigDecimal total = cart.getItems().stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotal(total);
    }
}