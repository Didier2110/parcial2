package com.SIGPROD.app.repository;

import com.SIGPROD.app.model.RoleEnum;
import com.SIGPROD.app.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
    List<User> findByRol(RoleEnum rol);
    List<User> findByActivo(boolean activo);
    List<User> findByActivoTrue();
}
