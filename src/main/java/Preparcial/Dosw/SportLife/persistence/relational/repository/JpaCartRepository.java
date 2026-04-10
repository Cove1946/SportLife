package Preparcial.Dosw.SportLife.persistence.relational.repository;

import Preparcial.Dosw.SportLife.persistence.relational.entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface JpaCartRepository extends JpaRepository<CartEntity, String> {
    Optional<CartEntity> findByUserId(String userId);
}