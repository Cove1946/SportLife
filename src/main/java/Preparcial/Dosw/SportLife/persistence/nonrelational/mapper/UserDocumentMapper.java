package Preparcial.Dosw.SportLife.persistence.nonrelational.mapper;

import Preparcial.Dosw.SportLife.core.model.User;
import Preparcial.Dosw.SportLife.persistence.nonrelational.document.UserDocument;
import org.springframework.stereotype.Component;

@Component
public class UserDocumentMapper {

    public UserDocument toDocument(User user) {
        UserDocument doc = new UserDocument();
        doc.setId(user.getId());
        doc.setNombre(user.getNombre());
        doc.setCorreo(user.getCorreo());
        doc.setPassword(user.getPassword());
        doc.setRol(user.getRol());
        doc.setActivo(user.getActivo());
        doc.setCreatedAt(user.getCreatedAt());
        return doc;
    }

    public User toModel(UserDocument doc) {
        User user = new User();
        user.setId(doc.getId());
        user.setNombre(doc.getNombre());
        user.setCorreo(doc.getCorreo());
        user.setPassword(doc.getPassword());
        user.setRol(doc.getRol());
        user.setActivo(doc.getActivo());
        user.setCreatedAt(doc.getCreatedAt());
        return user;
    }
}