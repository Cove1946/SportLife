package Preparcial.Dosw.SportLife.persistence;

import Preparcial.Dosw.SportLife.core.model.Cart;
import java.util.Optional;

public interface CartRepository {
    Cart save(Cart cart);
    Optional<Cart> findById(String id);
    Optional<Cart> findByUserId(String userId);
    void delete(String id);
    boolean existsById(String id);
}