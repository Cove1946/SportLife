package Preparcial.Dosw.SportLife.persistence;

import Preparcial.Dosw.SportLife.core.model.Order;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(String id);
    List<Order> findByUserId(String userId);
    void delete(String id);
    boolean existsById(String id);
}