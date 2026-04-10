package Preparcial.Dosw.SportLife.persistence;

import Preparcial.Dosw.SportLife.core.model.Categoria;
import Preparcial.Dosw.SportLife.core.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(String id);
    List<Product> findAll();
    List<Product> findByCategoria(Categoria categoria);
    List<Product> findByNombreContaining(String nombre);
    void delete(String id);
    boolean existsById(String id);
}