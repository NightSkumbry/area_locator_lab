package ru.ns.lab4.controller;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import ru.ns.lab4.dto.request.LoginRequest;
import ru.ns.lab4.dto.request.RegisterRequest;
import ru.ns.lab4.exception.ErrorResponse;
import ru.ns.lab4.exception.ValidationError;
import ru.ns.lab4.jwt.JwtUtil;
import ru.ns.lab4.service.UserService;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest request, BindingResult bindingResult, HttpServletResponse response) {
        log.info("Registration request received for user: {}", request.getUsername());

        if (userService.usernameExists(request.getUsername())) {
            bindingResult.rejectValue("username", "username.exists", "Username already exists");
        }

        if (bindingResult.hasErrors()) {
            List<ValidationError> errors = bindingResult.getFieldErrors().stream()
                    .map(error -> new ValidationError(error.getField(), error.getDefaultMessage()))
                    .collect(Collectors.toList());

            ErrorResponse errorResponse = new ErrorResponse(
                    LocalDateTime.now(),
                    HttpStatus.BAD_REQUEST.value(),
                    "Validation failed",
                    errors
            );
            log.warn("Registration failed for user: {} due to validation errors", request.getUsername());
            return ResponseEntity.badRequest().body(errorResponse);
        }

        userService.register(request.getUsername(), request.getPassword());
        log.info("Registration successful for user: {}", request.getUsername());

        String token = jwtUtil.generateToken(request.getUsername());
        Cookie cookie = new Cookie("authToken", token);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/api");
        cookie.setMaxAge(24 * 60 * 60);
        response.addCookie(cookie);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest request, HttpServletResponse response) {
        log.info("Login request received for user: {}", request.getUsername());
        try {
            if (!userService.authenticate(request.getUsername(), request.getPassword())) {
                ValidationError error = new ValidationError("password", "Invalid username or password");
                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        HttpStatus.UNAUTHORIZED.value(),
                        "Authentication failed",
                        List.of(error)
                );
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
            }

            String token = jwtUtil.generateToken(request.getUsername());
            Cookie cookie = new Cookie("authToken", token);
            cookie.setHttpOnly(true);
            cookie.setSecure(false);
            cookie.setPath("/api");
            cookie.setMaxAge(24 * 60 * 60);
            response.addCookie(cookie);

            log.info("Login successful for user: {}", request.getUsername());
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            log.warn("Login failed for user: {} - {}", request.getUsername(), e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletResponse response) {
        log.info("Logout request received");
        Cookie cookie = new Cookie("authToken", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/api");
        cookie.setMaxAge(0);
        response.addCookie(cookie);
        log.info("Logout successful");
        return ResponseEntity.ok().build();
    }

    @GetMapping("/status")
    public ResponseEntity<?> authStatus(@AuthenticationPrincipal String username) {
        if (username != null) {
            return ResponseEntity.ok(new AuthStatusResponse(true, username));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new AuthStatusResponse(false, null));
    }

    private record AuthStatusResponse(boolean authenticated, String username) {}
}