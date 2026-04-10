package Preparcial.Dosw.SportLife.persistence.relational.mapper;

import Preparcial.Dosw.SportLife.core.model.Product;
import Preparcial.Dosw.SportLife.persistence.relational.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductPersistenceMapper {

    public ProductEntity toEntity(Product p) {
        ProductEntity e = new ProductEntity();
        e.setId(p.getId());
        e.setNombre(p.getNombre());
        e.setDescripcion(p.getDescripcion());
        e.setCategoria(p.getCategoria());
        e.setPrecio(p.getPrecio());
        e.setStock(p.getStock());
        e.setImagenes(p.getImagenes());
        e.setEstado(p.getEstado());
        e.setCreatedAt(p.getCreatedAt());
        return e;
    }

    public Product toModel(ProductEntity e) {
        Product p = new Product();
        p.setId(e.getId());
        p.setNombre(e.getNombre());
        p.setDescripcion(e.getDescripcion());
        p.setCategoria(e.getCategoria());
        p.setPrecio(e.getPrecio());
        p.setStock(e.getStock());
        p.setImagenes(e.getImagenes());
        p.setEstado(e.getEstado());
        p.setCreatedAt(e.getCreatedAt());
        return p;
    }
}