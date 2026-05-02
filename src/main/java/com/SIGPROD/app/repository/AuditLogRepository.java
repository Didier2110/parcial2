package com.SIGPROD.app.repository;

import com.SIGPROD.app.model.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {
    List<AuditLog> findByUsuarioIdOrderByFechaDesc(String usuarioId);
    List<AuditLog> findByEntidadOrderByFechaDesc(String entidad);
    List<AuditLog> findTop50ByOrderByFechaDesc();
}
