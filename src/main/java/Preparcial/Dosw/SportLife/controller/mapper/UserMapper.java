package Preparcial.Dosw.SportLife.controller.mapper;

import Preparcial.Dosw.SportLife.controller.dto.UserDTO;
import Preparcial.Dosw.SportLife.core.model.Role;
import Preparcial.Dosw.SportLife.core.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toModel(UserDTO dto) {
        User user = new User();
        user.setId(dto.getId());
        user.setNombre(dto.getNombre());
        user.setCorreo(dto.getCorreo());
        user.setPassword(dto.getPassword());
        user.setRol(Role.COMPRADOR);
        user.setActivo(true);
        return user;
    }

    public UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setNombre(user.getNombre());
        dto.setCorreo(user.getCorreo());
        dto.setRol(user.getRol() != null ? user.getRol().name() : null);
        return dto;
    }
}