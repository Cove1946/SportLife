package Preparcial.Dosw.SportLife.controller;

import Preparcial.Dosw.SportLife.controller.dto.UserDTO;
import Preparcial.Dosw.SportLife.controller.dto.request.LoginRequestDTO;
import Preparcial.Dosw.SportLife.controller.dto.response.LoginResponseDTO;
import Preparcial.Dosw.SportLife.core.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description = "Registro e inicio de sesión")
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    @Operation(summary = "F01 - Registro de usuario")
    public ResponseEntity<UserDTO> register(@Valid @RequestBody UserDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.register(dto));
    }

    @PostMapping("/login")
    @Operation(summary = "F02 - Autenticación de usuario")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        return ResponseEntity.ok(userService.login(dto));
    }
}