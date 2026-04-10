package Preparcial.Dosw.SportLife.persistence.nonrelational.repository;

import Preparcial.Dosw.SportLife.persistence.nonrelational.document.OrderDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MongoOrderRepository extends MongoRepository<OrderDocument, String> {
    List<OrderDocument> findByUserId(String userId);
}