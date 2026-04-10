package Preparcial.Dosw.SportLife.controller.mapper;

import Preparcial.Dosw.SportLife.controller.dto.ProductDTO;
import Preparcial.Dosw.SportLife.core.model.Categoria;
import Preparcial.Dosw.SportLife.core.model.EstadoProducto;
import Preparcial.Dosw.SportLife.core.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toModel(ProductDTO dto) {
        Product product = new Product();
        product.setId(dto.getId());
        product.setNombre(dto.getNombre());
        product.setDescripcion(dto.getDescripcion());
        product.setCategoria(Categoria.valueOf(dto.getCategoria().toUpperCase()));
        product.setPrecio(dto.getPrecio());
        product.setStock(dto.getStock());
        product.setImagenes(dto.getImagenes());
        product.setEstado(EstadoProducto.ACTIVO);
        return product;
    }

    public ProductDTO toDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setNombre(product.getNombre());
        dto.setDescripcion(product.getDescripcion());
        dto.setCategoria(product.getCategoria() != null ? product.getCategoria().name() : null);
        dto.setPrecio(product.getPrecio());
        dto.setStock(product.getStock());
        dto.setImagenes(product.getImagenes());
        dto.setEstado(product.getEstado() != null ? product.getEstado().name() : null);
        return dto;
    }
}