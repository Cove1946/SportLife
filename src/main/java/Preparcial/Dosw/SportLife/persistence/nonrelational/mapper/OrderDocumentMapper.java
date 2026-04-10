package Preparcial.Dosw.SportLife.persistence.nonrelational.mapper;

import Preparcial.Dosw.SportLife.core.model.*;
import Preparcial.Dosw.SportLife.persistence.nonrelational.document.*;
import org.springframework.stereotype.Component;

@Component
public class OrderDocumentMapper {

    public OrderDocument toDocument(Order order) {
        OrderDocument doc = new OrderDocument();
        doc.setId(order.getId());
        doc.setUserId(order.getUserId());
        doc.setCartId(order.getCartId());
        doc.setTotal(order.getTotal());
        doc.setEstado(order.getEstado());
        doc.setCreatedAt(order.getCreatedAt());
        if (order.getItems() != null) {
            doc.setItems(order.getItems().stream().map(this::itemToEmbedded).toList());
        }
        if (order.getPayment() != null) {
            doc.setPayment(paymentToEmbedded(order.getPayment()));
        }
        return doc;
    }

    public Order toModel(OrderDocument doc) {
        Order order = new Order();
        order.setId(doc.getId());
        order.setUserId(doc.getUserId());
        order.setCartId(doc.getCartId());
        order.setTotal(doc.getTotal());
        order.setEstado(doc.getEstado());
        order.setCreatedAt(doc.getCreatedAt());
        if (doc.getItems() != null) {
            order.setItems(doc.getItems().stream().map(this::embeddedToItem).toList());
        }
        if (doc.getPayment() != null) {
            order.setPayment(embeddedToPayment(doc.getPayment()));
        }
        return order;
    }

    private OrderItemEmbedded itemToEmbedded(OrderItem item) {
        OrderItemEmbedded emb = new OrderItemEmbedded();
        emb.setId(item.getId());
        emb.setProductId(item.getProductId());
        emb.setNombreProducto(item.getNombreProducto());
        emb.setPrecioUnitario(item.getPrecioUnitario());
        emb.setCantidad(item.getCantidad());
        emb.setSubtotal(item.getSubtotal());
        return emb;
    }

    private OrderItem embeddedToItem(OrderItemEmbedded emb) {
        OrderItem item = new OrderItem();
        item.setId(emb.getId());
        item.setProductId(emb.getProductId());
        item.setNombreProducto(emb.getNombreProducto());
        item.setPrecioUnitario(emb.getPrecioUnitario());
        item.setCantidad(emb.getCantidad());
        item.setSubtotal(emb.getSubtotal());
        return item;
    }

    private PaymentEmbedded paymentToEmbedded(Payment p) {
        PaymentEmbedded emb = new PaymentEmbedded();
        emb.setId(p.getId());
        emb.setMetodoPago(p.getMetodoPago());
        emb.setEstado(p.getEstado());
        emb.setTransaccionId(p.getTransaccionId());
        emb.setFecha(p.getFecha());
        return emb;
    }

    private Payment embeddedToPayment(PaymentEmbedded emb) {
        Payment p = new Payment();
        p.setId(emb.getId());
        p.setMetodoPago(emb.getMetodoPago());
        p.setEstado(emb.getEstado());
        p.setTransaccionId(emb.getTransaccionId());
        p.setFecha(emb.getFecha());
        return p;
    }
}