package Preparcial.Dosw.SportLife.persistence.nonrelational.repository;

import Preparcial.Dosw.SportLife.core.model.Cart;
import Preparcial.Dosw.SportLife.persistence.CartRepository;
import Preparcial.Dosw.SportLife.persistence.nonrelational.mapper.CartDocumentMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
@Profile("mongo")
public class CartRepositoryMongoImpl implements CartRepository {

    private final MongoCartRepository repository;
    private final CartDocumentMapper mapper;

    public CartRepositoryMongoImpl(MongoCartRepository repository, CartDocumentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Cart save(Cart cart) {
        return mapper.toModel(repository.save(mapper.toDocument(cart)));
    }

    @Override
    public Optional<Cart> findById(String id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    public Optional<Cart> findByUserId(String userId) {
        return repository.findByUserId(userId).map(mapper::toModel);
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