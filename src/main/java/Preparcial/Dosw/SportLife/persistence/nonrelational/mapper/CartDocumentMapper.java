package Preparcial.Dosw.SportLife.persistence.nonrelational.mapper;

import Preparcial.Dosw.SportLife.core.model.Cart;
import Preparcial.Dosw.SportLife.core.model.CartItem;
import Preparcial.Dosw.SportLife.persistence.nonrelational.document.CartDocument;
import Preparcial.Dosw.SportLife.persistence.nonrelational.document.CartItemEmbedded;
import org.springframework.stereotype.Component;

@Component
public class CartDocumentMapper {

    public CartDocument toDocument(Cart cart) {
        CartDocument doc = new CartDocument();
        doc.setId(cart.getId());
        doc.setUserId(cart.getUserId());
        doc.setTotal(cart.getTotal());
        doc.setUpdatedAt(cart.getUpdatedAt());
        if (cart.getItems() != null) {
            doc.setItems(cart.getItems().stream().map(this::itemToEmbedded).toList());
        }
        return doc;
    }

    public Cart toModel(CartDocument doc) {
        Cart cart = new Cart();
        cart.setId(doc.getId());
        cart.setUserId(doc.getUserId());
        cart.setTotal(doc.getTotal());
        cart.setUpdatedAt(doc.getUpdatedAt());
        if (doc.getItems() != null) {
            cart.setItems(doc.getItems().stream().map(this::embeddedToItem).toList());
        }
        return cart;
    }

    private CartItemEmbedded itemToEmbedded(CartItem item) {
        CartItemEmbedded emb = new CartItemEmbedded();
        emb.setId(item.getId());
        emb.setProductId(item.getProductId());
        emb.setNombreProducto(item.getNombreProducto());
        emb.setCantidad(item.getCantidad());
        emb.setPrecioUnitario(item.getPrecioUnitario());
        emb.setSubtotal(item.getSubtotal());
        return emb;
    }

    private CartItem embeddedToItem(CartItemEmbedded emb) {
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