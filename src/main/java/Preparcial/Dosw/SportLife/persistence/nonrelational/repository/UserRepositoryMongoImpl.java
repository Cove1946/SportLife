package Preparcial.Dosw.SportLife.persistence.nonrelational.repository;

import Preparcial.Dosw.SportLife.core.model.User;
import Preparcial.Dosw.SportLife.persistence.UserRepository;
import Preparcial.Dosw.SportLife.persistence.nonrelational.mapper.UserDocumentMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("mongo")
public class UserRepositoryMongoImpl implements UserRepository {

    private final MongoUserRepository repository;
    private final UserDocumentMapper mapper;

    public UserRepositoryMongoImpl(MongoUserRepository repository, UserDocumentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public User save(User user) {
        return mapper.toModel(repository.save(mapper.toDocument(user)));
    }

    @Override
    public Optional<User> findById(String id) {
        return repository.findById(id).map(mapper::toModel);
    }

    @Override
    public Optional<User> findByCorreo(String correo) {
        return repository.findByCorreo(correo).map(mapper::toModel);
    }

    @Override
    public List<User> findAll() {
        return repository.findAll().stream().map(mapper::toModel).toList();
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existsById(String id) {
        return repository.existsById(id);
    }

    @Override
    public boolean existsByCorreo(String correo) {
        return repository.existsByCorreo(correo);
    }
}