package Preparcial.Dosw.SportLife.persistence.relational.mapper;

import Preparcial.Dosw.SportLife.core.model.User;
import Preparcial.Dosw.SportLife.persistence.relational.entity.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class UserPersistenceMapper {

    public UserEntity toEntity(User user) {
        UserEntity e = new UserEntity();
        e.setId(user.getId());
        e.setNombre(user.getNombre());
        e.setCorreo(user.getCorreo());
        e.setPassword(user.getPassword());
        e.setRol(user.getRol());
        e.setActivo(user.getActivo());
        e.setCreatedAt(user.getCreatedAt());
        return e;
    }

    public User toModel(UserEntity e) {
        User user = new User();
        user.setId(e.getId());
        user.setNombre(e.getNombre());
        user.setCorreo(e.getCorreo());
        user.setPassword(e.getPassword());
        user.setRol(e.getRol());
        user.setActivo(e.getActivo());
        user.setCreatedAt(e.getCreatedAt());
        return user;
    }
}