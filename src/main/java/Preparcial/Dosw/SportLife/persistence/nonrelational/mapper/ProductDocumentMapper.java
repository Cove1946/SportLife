package Preparcial.Dosw.SportLife.persistence.nonrelational.mapper;

import Preparcial.Dosw.SportLife.core.model.Product;
import Preparcial.Dosw.SportLife.persistence.nonrelational.document.ProductDocument;
import org.springframework.stereotype.Component;

@Component
public class ProductDocumentMapper {

    public ProductDocument toDocument(Product p) {
        ProductDocument doc = new ProductDocument();
        doc.setId(p.getId());
        doc.setNombre(p.getNombre());
        doc.setDescripcion(p.getDescripcion());
        doc.setCategoria(p.getCategoria());
        doc.setPrecio(p.getPrecio());
        doc.setStock(p.getStock());
        doc.setImagenes(p.getImagenes());
        doc.setEstado(p.getEstado());
        doc.setCreatedAt(p.getCreatedAt());
        return doc;
    }

    public Product toModel(ProductDocument doc) {
        Product p = new Product();
        p.setId(doc.getId());
        p.setNombre(doc.getNombre());
        p.setDescripcion(doc.getDescripcion());
        p.setCategoria(doc.getCategoria());
        p.setPrecio(doc.getPrecio());
        p.setStock(doc.getStock());
        p.setImagenes(doc.getImagenes());
        p.setEstado(doc.getEstado());
        p.setCreatedAt(doc.getCreatedAt());
        return p;
    }
}