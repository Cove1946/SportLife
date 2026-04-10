package Preparcial.Dosw.SportLife.persistence.nonrelational.repository;

import Preparcial.Dosw.SportLife.persistence.nonrelational.document.CartDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface MongoCartRepository extends MongoRepository<CartDocument, String> {
    Optional<CartDocument> findByUserId(String userId);
}