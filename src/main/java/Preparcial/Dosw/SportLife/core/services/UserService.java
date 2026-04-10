package Preparcial.Dosw.SportLife.core.services;

import Preparcial.Dosw.SportLife.controller.dto.LoginRequestDTO;
import Preparcial.Dosw.SportLife.controller.dto.UserDTO;
import Preparcial.Dosw.SportLife.controller.dto.response.LoginResponseDTO;
import Preparcial.Dosw.SportLife.controller.handlers.ConflictException;
import Preparcial.Dosw.SportLife.controller.handlers.UnauthorizedException;
import Preparcial.Dosw.SportLife.controller.mapper.UserMapper;
import Preparcial.Dosw.SportLife.core.model.Role;
import Preparcial.Dosw.SportLife.core.model.User;
import Preparcial.Dosw.SportLife.core.utils.JwtUtil;
import Preparcial.Dosw.SportLife.persistence.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    public UserDTO register(UserDTO dto) {
        if (userRepository.existsByCorreo(dto.getCorreo())) {
            throw new ConflictException("El correo ya se encuentra registrado");
        }
        User user = userMapper.toModel(dto);
        user.setId(UUID.randomUUID().toString());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRol(Role.COMPRADOR);
        user.setActivo(true);
        user.setCreatedAt(LocalDateTime.now());
        User saved = userRepository.save(user);
        return userMapper.toDTO(saved);
    }

    public LoginResponseDTO login(Preparcial.Dosw.SportLife.controller.dto.request.@Valid @org.checkerframework.checker.nullness.qual.MonotonicNonNull LoginRequestDTO dto) {
        User user = userRepository.findByCorreo(dto.getCorreo())
                .orElseThrow(() -> new UnauthorizedException("Correo o contraseña incorrectos"));
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Correo o contraseña incorrectos");
        }
        String token = jwtUtil.generateToken(user.getId(), user.getCorreo(), user.getRol().name());
        LoginResponseDTO response = new LoginResponseDTO();
        response.setToken(token);
        response.setTipo("Bearer");
        response.setExpiracion("24h");
        response.setUserId(user.getId());
        response.setNombre(user.getNombre());
        response.setRol(user.getRol().name());
        return response;
    }
}