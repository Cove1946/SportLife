package Preparcial.Dosw.SportLife.persistence.nonrelational.repository;

import Preparcial.Dosw.SportLife.persistence.nonrelational.document.UserDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface MongoUserRepository extends MongoRepository<UserDocument, String> {
    Optional<UserDocument> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}