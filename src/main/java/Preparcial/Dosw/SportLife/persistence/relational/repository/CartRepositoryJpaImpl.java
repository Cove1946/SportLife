package Preparcial.Dosw.SportLife.persistence.relational.repository;

import Preparcial.Dosw.SportLife.core.model.Cart;
import Preparcial.Dosw.SportLife.persistence.CartRepository;
import Preparcial.Dosw.SportLife.persistence.relational.mapper.CartPersistenceMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
@Profile("relational")
public class CartRepositoryJpaImpl implements CartRepository {

    private final JpaCartRepository repository;
    private final CartPersistenceMapper mapper;

    public CartRepositoryJpaImpl(JpaCartRepository repository, CartPersistenceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Cart save(Cart cart) {
        return mapper.toModel(repository.save(mapper.toEntity(cart)));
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