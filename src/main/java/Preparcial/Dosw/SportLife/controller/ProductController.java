package Preparcial.Dosw.SportLife.controller;

import Preparcial.Dosw.SportLife.controller.dto.ProductDTO;
import Preparcial.Dosw.SportLife.controller.handlers.BusinessException;
import Preparcial.Dosw.SportLife.core.model.Categoria;
import Preparcial.Dosw.SportLife.core.services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Gestión y catálogo de productos")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @Operation(summary = "F03 - Crear producto")
    public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @Operation(summary = "F03 - Editar producto")
    public ResponseEntity<ProductDTO> update(@PathVariable String id,
                                             @Valid @RequestBody ProductDTO dto) {
        return ResponseEntity.ok(productService.update(id, dto));
    }

    @PatchMapping("/{id}/estado")
    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @Operation(summary = "F03 - Cambiar estado del producto")
    public ResponseEntity<ProductDTO> updateStatus(@PathVariable String id,
                                                   @RequestParam String estado) {
        return ResponseEntity.ok(productService.updateStatus(id, estado));
    }

    @GetMapping
    @Operation(summary = "F04/F05 - Catálogo y filtros de productos")
    public ResponseEntity<List<ProductDTO>> getAll(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String nombre,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {

        if (categoria == null && nombre == null) {
            return ResponseEntity.ok(productService.getAll(page, pageSize));
        }
        Categoria cat = null;
        if (categoria != null) {
            try {
                cat = Categoria.valueOf(categoria.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new BusinessException("La categoría especificada no es válida",
                        org.springframework.http.HttpStatus.BAD_REQUEST);
            }
        }
        return ResponseEntity.ok(productService.search(cat, nombre, page, pageSize));
    }

    @GetMapping("/{id}")
    @Operation(summary = "F06 - Detalle de producto")
    public ResponseEntity<ProductDTO> getById(@PathVariable String id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @GetMapping("/{id}/stock")
    @Operation(summary = "F08 - Validación de stock")
    public ResponseEntity<Map<String, Object>> checkStock(@PathVariable String id,
                                                          @RequestParam int cantidad) {
        return ResponseEntity.ok(productService.checkStock(id, cantidad));
    }
}