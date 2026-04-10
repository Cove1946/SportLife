package Preparcial.Dosw.SportLife.persistence.relational.repository;

import Preparcial.Dosw.SportLife.persistence.relational.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, String> {
    Optional<UserEntity> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}