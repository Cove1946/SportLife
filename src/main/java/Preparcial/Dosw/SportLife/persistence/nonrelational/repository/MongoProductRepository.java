package Preparcial.Dosw.SportLife.persistence.nonrelational.repository;

import Preparcial.Dosw.SportLife.core.model.Categoria;
import Preparcial.Dosw.SportLife.persistence.nonrelational.document.ProductDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MongoProductRepository extends MongoRepository<ProductDocument, String> {
    List<ProductDocument> findByCategoria(Categoria categoria);
    List<ProductDocument> findByNombreContainingIgnoreCase(String nombre);
}