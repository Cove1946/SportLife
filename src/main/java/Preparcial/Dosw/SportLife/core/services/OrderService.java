package Preparcial.Dosw.SportLife.core.services;

import Preparcial.Dosw.SportLife.controller.dto.OrderDTO;
import Preparcial.Dosw.SportLife.controller.dto.request.PaymentRequestDTO;

import Preparcial.Dosw.SportLife.controller.handlers.BusinessException;
import Preparcial.Dosw.SportLife.controller.handlers.ConflictException;
import Preparcial.Dosw.SportLife.controller.handlers.ForbiddenException;
import Preparcial.Dosw.SportLife.controller.handlers.ResourceNotFoundException;
import Preparcial.Dosw.SportLife.controller.mapper.OrderMapper;
import Preparcial.Dosw.SportLife.core.model.*;
import Preparcial.Dosw.SportLife.persistence.CartRepository;
import Preparcial.Dosw.SportLife.persistence.OrderRepository;
import Preparcial.Dosw.SportLife.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService{

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    public OrderDTO processPayment(String userId, PaymentRequestDTO dto) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("El carrito especificado no existe"));

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new BusinessException("El carrito no contiene productos", HttpStatus.BAD_REQUEST);
        }

        for (CartItem item : cart.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + item.getProductId()));
            if (product.getStock() < item.getCantidad()) {
                throw new ConflictException("Uno o más productos no tienen stock suficiente");
            }
        }

        Order order = new Order();
        order.setId(UUID.randomUUID().toString());
        order.setUserId(userId);
        order.setCartId(cart.getId());
        order.setItems(buildOrderItems(cart.getItems()));
        order.setTotal(cart.getTotal());
        order.setEstado(OrderStatus.PENDIENTE);
        order.setCreatedAt(LocalDateTime.now());

        Payment payment = new Payment();
        payment.setId(UUID.randomUUID().toString());
        payment.setMetodoPago(MetodoPago.valueOf(dto.getMetodoPago().toUpperCase()));
        payment.setEstado(PaymentStatus.PENDIENTE);
        payment.setFecha(LocalDateTime.now());
        order.setPayment(payment);

        return orderMapper.toDTO(orderRepository.save(order));
    }

    public OrderDTO confirmPayment(String orderId, String estadoPago, String referenciaPago) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("La orden especificada no existe"));

        if (order.getEstado() != OrderStatus.PENDIENTE) {
            throw new ConflictException("La orden no se encuentra en estado PENDING");
        }

        for (OrderItem item : order.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));
            product.setStock(product.getStock() - item.getCantidad());
            productRepository.save(product);
        }

        order.setEstado(OrderStatus.PAID);
        order.getPayment().setEstado(PaymentStatus.APROBADO);
        order.getPayment().setTransaccionId(UUID.randomUUID().toString());
        order.getPayment().setFecha(LocalDateTime.now());

        cartRepository.findById(order.getCartId()).ifPresent(cart -> {
            cart.setItems(new ArrayList<>());
            cart.setTotal(BigDecimal.ZERO);
            cart.setUpdatedAt(LocalDateTime.now());
            cartRepository.save(cart);
        });

        return orderMapper.toDTO(orderRepository.save(order));
    }

    public OrderDTO rejectPayment(String orderId, String estadoPago, String motivoRechazo) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("La orden especificada no existe"));

        if (order.getEstado() != OrderStatus.PENDIENTE) {
            throw new ConflictException("La orden no se encuentra en estado PENDING");
        }

        order.setEstado(OrderStatus.REJECTED);
        order.getPayment().setEstado(PaymentStatus.RECHAZADO);
        order.getPayment().setFecha(LocalDateTime.now());

        return orderMapper.toDTO(orderRepository.save(order));
    }

    public OrderDTO getTransaction(String orderId, String userId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("La orden especificada no existe"));

        if (!order.getUserId().equals(userId)) {
            throw new ForbiddenException("No tiene permisos para consultar esta orden");
        }
        if (order.getEstado() != OrderStatus.PAID) {
            throw new ConflictException("La orden no cuenta con una transacción aprobada");
        }
        return orderMapper.toDTO(order);
    }

    private List<OrderItem> buildOrderItems(List<CartItem> cartItems) {
        List<OrderItem> items = new ArrayList<>();
        for (CartItem ci : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setId(UUID.randomUUID().toString());
            oi.setProductId(ci.getProductId());
            oi.setNombreProducto(ci.getNombreProducto());
            oi.setPrecioUnitario(ci.getPrecioUnitario());
            oi.setCantidad(ci.getCantidad());
            oi.setSubtotal(ci.getSubtotal());
            items.add(oi);
        }
        return items;
    }
}