package com.SIGPROD.app.service;

import com.SIGPROD.app.model.Requirement;
import com.SIGPROD.app.model.RequirementStatus;
import com.SIGPROD.app.repository.RequirementRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RequirementService {

    private static final Logger log = LoggerFactory.getLogger(RequirementService.class);

    private final RequirementRepository requirementRepository;
    private final AuditService auditService;

    @Autowired
    public RequirementService(RequirementRepository requirementRepository, AuditService auditService) {
        this.requirementRepository = requirementRepository;
        this.auditService = auditService;
    }

    public Requirement create(Requirement requirement) {
        Requirement saved = requirementRepository.save(requirement);
        auditService.log("CREATE", "Requirement", saved.getId(),
                "Requisito creado: " + saved.getCodigo() + " - " + saved.getNombre());
        return saved;
    }

    public List<Requirement> findAll() {
        return requirementRepository.findAll();
    }

    public Optional<Requirement> findById(String id) {
        return requirementRepository.findById(id);
    }

    public List<Requirement> findByProject(String proyectoId) {
        return requirementRepository.findByProyectoId(proyectoId);
    }

    public Requirement update(String id, Requirement updated) {
        Requirement existing = requirementRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Requisito no encontrado: " + id));
        existing.setCodigo(updated.getCodigo());
        existing.setNombre(updated.getNombre());
        existing.setDescripcion(updated.getDescripcion());
        existing.setTipo(updated.getTipo());
        existing.setPrioridad(updated.getPrioridad());
        existing.setEstado(updated.getEstado());
        existing.setCriteriosAceptacion(updated.getCriteriosAceptacion());
        existing.setVersion(existing.getVersion() + 1);
        Requirement saved = requirementRepository.save(existing);
        auditService.log("UPDATE", "Requirement", id, "Requisito actualizado: " + saved.getCodigo());
        return saved;
    }

    public void updateStatus(String id, RequirementStatus status) {
        Requirement req = requirementRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Requisito no encontrado: " + id));
        req.setEstado(status);
        requirementRepository.save(req);
        auditService.log("UPDATE", "Requirement", id, "Estado cambiado a: " + status);
    }

    public void delete(String id) {
        requirementRepository.deleteById(id);
        auditService.log("DELETE", "Requirement", id, "Requisito eliminado");
    }

    public long countByProject(String proyectoId) {
        return requirementRepository.countByProyectoId(proyectoId);
    }
}
