package Preparcial.Dosw.SportLife.controller.mapper;

import Preparcial.Dosw.SportLife.controller.dto.OrderDTO;
import Preparcial.Dosw.SportLife.controller.dto.OrderItemDTO;
import Preparcial.Dosw.SportLife.core.model.Order;
import Preparcial.Dosw.SportLife.core.model.OrderItem;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
public class OrderMapper {

    public OrderDTO toDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setUserId(order.getUserId());
        dto.setTotal(order.getTotal());
        dto.setEstado(order.getEstado() != null ? order.getEstado().name() : null);
        dto.setCreatedAt(order.getCreatedAt());
        if (order.getPayment() != null) {
            dto.setTransaccionId(order.getPayment().getTransaccionId());
        }
        if (order.getItems() != null) {
            dto.setItems(order.getItems().stream().map(this::itemtoDTO).collect(Collectors.toList()));
        }
        return dto;
    }

    public OrderItemDTO itemtoDTO(OrderItem item) {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setId(item.getId());
        dto.setProductId(item.getProductId());
        dto.setNombreProducto(item.getNombreProducto());
        dto.setPrecioUnitario(item.getPrecioUnitario());
        dto.setCantidad(item.getCantidad());
        dto.setSubtotal(item.getSubtotal());
        return dto;
    }
}