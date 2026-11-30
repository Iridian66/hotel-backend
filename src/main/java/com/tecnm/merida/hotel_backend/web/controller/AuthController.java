package com.tecnm.merida.hotel_backend.web.controller;

import com.tecnm.merida.hotel_backend.domain.dto.LoginRequest;
import com.tecnm.merida.hotel_backend.domain.dto.LoginResponse;
import com.tecnm.merida.hotel_backend.persistence.crud.HuespedCrudRepository;
import com.tecnm.merida.hotel_backend.persistence.entity.Huesped;
import com.tecnm.merida.hotel_backend.web.security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@Tag(name = "Auth", description = "Authentication endpoints")
public class AuthController {

    private final HuespedCrudRepository huespedRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(HuespedCrudRepository huespedRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.huespedRepository = huespedRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    @Operation(summary = "Login guest", description = "Authenticates a guest with email and password and returns a JWT token")
    @ApiResponse(responseCode = "200", description = "Successful login")
    @ApiResponse(responseCode = "401", description = "Invalid credentials")
    public ResponseEntity<?> login(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Guest credentials",
                    required = true,
                    content = @Content(examples = @ExampleObject(value = "{\"email\": \"carlos@correo.com\", \"password\": \"123456\"}"))
            )
            @RequestBody LoginRequest request) {

        Optional<Huesped> huespedOpt = huespedRepository.findByCorreoElectronico(request.getEmail());

        if (huespedOpt.isPresent() && passwordEncoder.matches(request.getPassword(), huespedOpt.get().getPassword())) {
            String token = jwtUtil.generateToken(huespedOpt.get().getCorreoElectronico());
            return ResponseEntity.ok(new LoginResponse(token));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
    }
}
