package com.musicstore.authservice.service;

import com.musicstore.authservice.model.Role;
import com.musicstore.authservice.model.User;
import com.musicstore.authservice.repository.RoleRepository;
import com.musicstore.authservice.repository.UserRepository;
import com.musicstore.authservice.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {

    private static final Logger logger = LoggerFactory.getLogger(AuthService.class);

    private final UserRepository  userRepository;
    private final RoleRepository  roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil         jwtUtil;

    public AuthService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.userRepository  = userRepository;
        this.roleRepository  = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil         = jwtUtil;
    }

    public Map<String, Object> login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException(
                        "Usuario no encontrado: " + username));
        if (!user.getEnabled()) {
            throw new RuntimeException("Usuario desactivado");
        }
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Credenciales incorrectas");
        }
        String token = jwtUtil.generateToken(
                user.getUsername(), user.getRole().getName());
        logger.info("Login exitoso para usuario: {}", username);
        Map<String, Object> response = new HashMap<>();
        response.put("token",    token);
        response.put("username", user.getUsername());
        response.put("email",    user.getEmail());
        response.put("role",     user.getRole().getName());
        return response;
    }

    public User register(String username, String email,
                         String password, String roleName) {
        if (userRepository.existsByUsername(username)) {
            throw new RuntimeException("El username ya está en uso: " + username);
        }
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("El email ya está en uso: " + email);
        }
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException(
                        "Rol no encontrado: " + roleName));
        User user = new User(username, email,
                passwordEncoder.encode(password), role);
        logger.info("Registrando nuevo usuario: {}", username);
        return userRepository.save(user);
    }

    public Map<String, Object> validateToken(String token) {
        if (!jwtUtil.validateToken(token)) {
            throw new RuntimeException("Token inválido o expirado");
        }
        Map<String, Object> response = new HashMap<>();
        response.put("valid",    true);
        response.put("username", jwtUtil.extractUsername(token));
        response.put("role",     jwtUtil.extractRole(token));
        return response;
    }

    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public void toggleUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Usuario no encontrado con id: " + id));
        user.setEnabled(!user.getEnabled());
        userRepository.save(user);
        logger.info("Usuario {} — enabled: {}", user.getUsername(), user.getEnabled());
    }
}
