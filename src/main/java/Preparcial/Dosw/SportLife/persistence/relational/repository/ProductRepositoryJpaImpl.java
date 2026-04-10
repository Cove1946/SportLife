package Preparcial.Dosw.SportLife.persistence.relational.repository;

import Preparcial.Dosw.SportLife.core.model.Categoria;
import Preparcial.Dosw.SportLife.core.model.Product;
import Preparcial.Dosw.SportLife.persistence.ProductRepository;
import Preparcial.Dosw.SportLife.persistence.relational.mapper.ProductPersistenceMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("relational")
public class ProductRepositoryJpaImpl implements ProductRepository {

    private final JpaProductRepository repository;
    private final ProductPersistenceMapper mapper;

    public ProductRepositoryJpaImpl(JpaProductRepository repository, ProductPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Product save(Product product) {
        return mapper.toModel(repository.save(mapper.toEntity(product)));
    }

    @Override
    public Optional<Product> findById(String id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll().stream().map(mapper::toModel).toList();
    }

    @Override
    public List<Product> findByCategoria(Categoria categoria) {
        return repository.findByCategoria(categoria).stream().map(mapper::toModel).toList();
    }

    @Override
    public List<Product> findByNombreContaining(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre).stream().map(mapper::toModel).toList();
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(String id) {
        return repository.existsById(id);
    }
}