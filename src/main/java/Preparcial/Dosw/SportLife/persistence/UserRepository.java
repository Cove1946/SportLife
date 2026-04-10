package Preparcial.Dosw.SportLife.persistence;

import Preparcial.Dosw.SportLife.core.model.User;
import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(String id);
    Optional<User> findByCorreo(String correo);
    List<User> findAll();
    void delete(String id);
    boolean existsById(String id);
    boolean existsByCorreo(String correo);
}