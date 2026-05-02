package com.SIGPROD.app.service;

import com.SIGPROD.app.dto.UserDto;
import com.SIGPROD.app.model.RoleEnum;
import com.SIGPROD.app.model.User;
import com.SIGPROD.app.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuditService auditService;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuditService auditService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.auditService = auditService;
    }

    public User register(UserDto dto) {
        if (userRepository.existsByCorreo(dto.getCorreo())) {
            throw new IllegalArgumentException("Ya existe un usuario con el correo: " + dto.getCorreo());
        }
        User user = new User();
        user.setNombre(dto.getNombre());
        user.setApellido(dto.getApellido());
        user.setCorreo(dto.getCorreo());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setTelefono(dto.getTelefono());
        user.setRol(dto.getRol());
        user.setActivo(true);
        User saved = userRepository.save(user);
        auditService.log("CREATE", "User", saved.getId(), "Usuario creado: " + saved.getCorreo());
        return saved;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public List<User> findActive() {
        return userRepository.findByActivoTrue();
    }

    public Optional<User> findById(String id) {
        return userRepository.findById(id);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByCorreo(email);
    }

    public List<User> findByRole(RoleEnum rol) {
        return userRepository.findByRol(rol);
    }

    public User update(String id, UserDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + id));
        user.setNombre(dto.getNombre());
        user.setApellido(dto.getApellido());
        user.setTelefono(dto.getTelefono());
        user.setRol(dto.getRol());
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        }
        User saved = userRepository.save(user);
        auditService.log("UPDATE", "User", id, "Usuario actualizado: " + saved.getCorreo());
        return saved;
    }

    public void toggleActive(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + id));
        user.setActivo(!user.isActivo());
        userRepository.save(user);
        auditService.log("UPDATE", "User", id, "Estado cambiado para: " + user.getCorreo());
    }

    public long count() {
        return userRepository.count();
    }
}
