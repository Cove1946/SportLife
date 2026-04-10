package Preparcial.Dosw.SportLife.core.services;

import Preparcial.Dosw.SportLife.controller.dto.ProductDTO;
import Preparcial.Dosw.SportLife.controller.handlers.ResourceNotFoundException;
import Preparcial.Dosw.SportLife.controller.handlers.ConflictException;
import Preparcial.Dosw.SportLife.controller.mapper.ProductMapper;
import Preparcial.Dosw.SportLife.core.model.Categoria;
import Preparcial.Dosw.SportLife.core.model.EstadoProducto;
import Preparcial.Dosw.SportLife.core.model.Product;
import Preparcial.Dosw.SportLife.core.services.ProductService;
import Preparcial.Dosw.SportLife.persistence.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService{

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductDTO create(ProductDTO dto) {
        Categoria categoria = parseCategoria(dto.getCategoria());
        List<Product> existentes = productRepository.findByCategoria(categoria);
        boolean nombreDuplicado = existentes.stream()
                .anyMatch(p -> p.getNombre().equalsIgnoreCase(dto.getNombre()));
        if (nombreDuplicado) {
            throw new ConflictException("Ya existe un producto con ese nombre en la categoría " + categoria);
        }
        Product product = productMapper.toModel(dto);
        product.setId(UUID.randomUUID().toString());
        product.setCategoria(categoria);
        product.setEstado(EstadoProducto.ACTIVO);
        product.setCreatedAt(LocalDateTime.now());
        return productMapper.toDTO(productRepository.save(product));
    }


    public ProductDTO update(String id, ProductDTO dto) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El producto especificado no existe"));
        existing.setNombre(dto.getNombre());
        existing.setDescripcion(dto.getDescripcion());
        existing.setCategoria(parseCategoria(dto.getCategoria()));
        existing.setPrecio(dto.getPrecio());
        existing.setStock(dto.getStock());
        existing.setImagenes(dto.getImagenes() != null ? dto.getImagenes() : new ArrayList<>());
        return productMapper.toDTO(productRepository.save(existing));
    }

    public ProductDTO updateStatus(String id, String estado) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El producto especificado no existe"));
        existing.setEstado(EstadoProducto.valueOf(estado.toUpperCase()));
        return productMapper.toDTO(productRepository.save(existing));
    }

    public List<ProductDTO> getAll(int page, int pageSize) {
        return productRepository.findAll().stream()
                .filter(p -> p.getEstado() == EstadoProducto.ACTIVO)
                .skip((long) (page - 1) * pageSize)
                .limit(pageSize)
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> search(Categoria categoria, String nombre, int page, int pageSize) {
        List<Product> result;
        if (categoria != null && nombre != null) {
            result = productRepository.findByCategoria(categoria).stream()
                    .filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                    .collect(Collectors.toList());
        } else if (categoria != null) {
            result = productRepository.findByCategoria(categoria);
        } else {
            result = productRepository.findByNombreContaining(nombre);
        }
        return result.stream()
                .filter(p -> p.getEstado() == EstadoProducto.ACTIVO)
                .skip((long) (page - 1) * pageSize)
                .limit(pageSize)
                .map(productMapper::toDTO)
                .collect(Collectors.toList());
    }


    public ProductDTO getById(String id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El producto especificado no existe"));
        return productMapper.toDTO(p);
    }

    public Map<String, Object> checkStock(String productId, int cantidad) {
        Product p = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("El producto especificado no existe"));
        Map<String, Object> result = new HashMap<>();
        result.put("producto_id", productId);
        result.put("stock_actual", p.getStock());
        result.put("disponible", p.getStock() >= cantidad);
        return result;
    }

    private Categoria parseCategoria(String value) {
        try {
            return Categoria.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new Preparcial.Dosw.SportLife.controller.handlers.BusinessException(
                    "La categoría especificada no es válida",
                    org.springframework.http.HttpStatus.BAD_REQUEST
            );
        }
    }
}