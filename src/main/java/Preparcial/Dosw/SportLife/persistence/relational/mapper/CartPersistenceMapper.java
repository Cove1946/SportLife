package Preparcial.Dosw.SportLife.persistence.relational.mapper;

import Preparcial.Dosw.SportLife.core.model.Cart;
import Preparcial.Dosw.SportLife.core.model.CartItem;
import Preparcial.Dosw.SportLife.persistence.relational.entity.CartEntity;
import Preparcial.Dosw.SportLife.persistence.relational.entity.CartItemEmbeddable;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class CartPersistenceMapper {

    public CartEntity toEntity(Cart cart) {
        CartEntity e = new CartEntity();
        e.setId(cart.getId());
        e.setUserId(cart.getUserId());
        e.setTotal(cart.getTotal());
        e.setUpdatedAt(cart.getUpdatedAt());
        if (cart.getItems() != null) {
            e.setItems(cart.getItems().stream().map(this::itemToEmbeddable).toList());
        }
        return e;
    }

    public Cart toModel(CartEntity e) {
        Cart cart = new Cart();
        cart.setId(e.getId());
        cart.setUserId(e.getUserId());
        cart.setTotal(e.getTotal());
        cart.setUpdatedAt(e.getUpdatedAt());
        if (e.getItems() != null) {
            cart.setItems(e.getItems().stream().map(this::embeddableToItem).toList());
        }
        return cart;
    }

    private CartItemEmbeddable itemToEmbeddable(CartItem item) {
        CartItemEmbeddable emb = new CartItemEmbeddable();
        emb.setId(item.getId());
        emb.setProductId(item.getProductId());
        emb.setNombreProducto(item.getNombreProducto());
        emb.setCantidad(item.getCantidad());
        emb.setPrecioUnitario(item.getPrecioUnitario());
        emb.setSubtotal(item.getSubtotal());
        return emb;
    }

    private CartItem embeddableToItem(CartItemEmbeddable emb) {
        CartItem item = new CartItem();
        item.setId(emb.getId());
        item.setProductId(emb.getProductId());
        item.setNombreProducto(emb.getNombreProducto());
        item.setCantidad(emb.getCantidad());
        item.setPrecioUnitario(emb.getPrecioUnitario());
        item.setSubtotal(emb.getSubtotal());
        return item;
    }
}