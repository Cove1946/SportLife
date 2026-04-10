package Preparcial.Dosw.SportLife.controller.mapper;

import Preparcial.Dosw.SportLife.controller.dto.CartDTO;
import Preparcial.Dosw.SportLife.controller.dto.CartItemDTO;
import Preparcial.Dosw.SportLife.core.model.Cart;
import Preparcial.Dosw.SportLife.core.model.CartItem;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CartMapper {

    public CartDTO toDTO(Cart cart) {
        CartDTO dto = new CartDTO();
        dto.setId(cart.getId());
        dto.setUserId(cart.getUserId());
        dto.setTotal(cart.getTotal());
        if (cart.getItems() != null) {
            dto.setItems(cart.getItems().stream().map(this::itemtoDTO).collect(Collectors.toList()));
        }
        return dto;
    }

    public CartItemDTO itemtoDTO(CartItem item) {
        CartItemDTO dto = new CartItemDTO();
        dto.setId(item.getId());
        dto.setProductId(item.getProductId());
        dto.setNombreProducto(item.getNombreProducto());
        dto.setCantidad(item.getCantidad());
        dto.setPrecioUnitario(item.getPrecioUnitario());
        dto.setSubtotal(item.getSubtotal());
        return dto;
    }
}