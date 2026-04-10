package Preparcial.Dosw.SportLife.persistence.nonrelational.repository;

import Preparcial.Dosw.SportLife.core.model.Order;
import Preparcial.Dosw.SportLife.persistence.OrderRepository;
import Preparcial.Dosw.SportLife.persistence.nonrelational.mapper.OrderDocumentMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("mongo")
public class OrderRepositoryMongoImpl implements OrderRepository {

    private final MongoOrderRepository repository;
    private final OrderDocumentMapper mapper;

    public OrderRepositoryMongoImpl(MongoOrderRepository repository, OrderDocumentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Order save(Order order) {
        return mapper.toModel(repository.save(mapper.toDocument(order)));
    }

    @Override
    public Optional<Order> findById(String id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    public List<Order> findByUserId(String userId) {
        return repository.findByUserId(userId).stream().map(mapper::toModel).toList();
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