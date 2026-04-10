package Preparcial.Dosw.SportLife.persistence.relational.repository;

import Preparcial.Dosw.SportLife.core.model.Categoria;
import Preparcial.Dosw.SportLife.persistence.relational.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JpaProductRepository extends JpaRepository<ProductEntity, String> {
    List<ProductEntity> findByCategoria(Categoria categoria);
    List<ProductEntity> findByNombreContainingIgnoreCase(String nombre);
}