package Preparcial.Dosw.SportLife.persistence.relational.mapper;

import Preparcial.Dosw.SportLife.core.model.*;
import Preparcial.Dosw.SportLife.persistence.relational.entity.*;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class OrderPersistenceMapper {

    public OrderEntity toEntity(Order order) {
        OrderEntity e = new OrderEntity();
        e.setId(order.getId());
        e.setUserId(order.getUserId());
        e.setCartId(order.getCartId());
        e.setTotal(order.getTotal());
        e.setEstado(order.getEstado());
        e.setCreatedAt(order.getCreatedAt());
        if (order.getItems() != null) {
            e.setItems(order.getItems().stream().map(this::itemToEmbeddable).toList());
        }
        if (order.getPayment() != null) {
            e.setPayment(paymentToEmbeddable(order.getPayment()));
        }
        return e;
    }

    public Order toModel(OrderEntity e) {
        Order order = new Order();
        order.setId(e.getId());
        order.setUserId(e.getUserId());
        order.setCartId(e.getCartId());
        order.setTotal(e.getTotal());
        order.setEstado(e.getEstado());
        order.setCreatedAt(e.getCreatedAt());
        if (e.getItems() != null) {
            order.setItems(e.getItems().stream().map(this::embeddableToItem).toList());
        }
        if (e.getPayment() != null) {
            order.setPayment(embeddableToPayment(e.getPayment()));
        }
        return order;
    }

    private OrderItemEmbeddable itemToEmbeddable(OrderItem item) {
        OrderItemEmbeddable emb = new OrderItemEmbeddable();
        emb.setId(item.getId());
        emb.setProductId(item.getProductId());
        emb.setNombreProducto(item.getNombreProducto());
        emb.setPrecioUnitario(item.getPrecioUnitario());
        emb.setCantidad(item.getCantidad());
        emb.setSubtotal(item.getSubtotal());
        return emb;
    }

    private OrderItem embeddableToItem(OrderItemEmbeddable emb) {
        OrderItem item = new OrderItem();
        item.setId(emb.getId());
        item.setProductId(emb.getProductId());
        item.setNombreProducto(emb.getNombreProducto());
        item.setPrecioUnitario(emb.getPrecioUnitario());
        item.setCantidad(emb.getCantidad());
        item.setSubtotal(emb.getSubtotal());
        return item;
    }

    private PaymentEmbeddable paymentToEmbeddable(Payment p) {
        PaymentEmbeddable emb = new PaymentEmbeddable();
        emb.setId(p.getId());
        emb.setMetodoPago(p.getMetodoPago());
        emb.setEstado(p.getEstado());
        emb.setTransaccionId(p.getTransaccionId());
        emb.setFecha(p.getFecha());
        return emb;
    }

    private Payment embeddableToPayment(PaymentEmbeddable emb) {
        Payment p = new Payment();
        p.setId(emb.getId());
        p.setMetodoPago(emb.getMetodoPago());
        p.setEstado(emb.getEstado());
        p.setTransaccionId(emb.getTransaccionId());
        p.setFecha(emb.getFecha());
        return p;
    }
}