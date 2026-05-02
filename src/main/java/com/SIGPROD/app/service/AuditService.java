package com.SIGPROD.app.service;

import com.SIGPROD.app.model.AuditLog;
import com.SIGPROD.app.repository.AuditLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuditService {

    private static final Logger log = LoggerFactory.getLogger(AuditService.class);

    private final AuditLogRepository auditLogRepository;

    @Autowired
    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void log(String accion, String entidad, String entidadId, String descripcion) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String email = (auth != null) ? auth.getName() : "Sistema";

            AuditLog entry = new AuditLog();
            entry.setUsuarioEmail(email);
            entry.setAccion(accion);
            entry.setEntidad(entidad);
            entry.setEntidadId(entidadId);
            entry.setDescripcion(descripcion);
            entry.setFecha(LocalDateTime.now());

            auditLogRepository.save(entry);
            log.debug("AUDIT [{}] {} {} - {}", accion, entidad, entidadId, descripcion);
        } catch (Exception e) {
            log.error("Error al registrar auditoría: {}", e.getMessage());
        }
    }

    public List<AuditLog> findRecent() {
        return auditLogRepository.findTop50ByOrderByFechaDesc();
    }
}
