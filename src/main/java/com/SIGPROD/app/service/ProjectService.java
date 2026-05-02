package com.SIGPROD.app.service;

import com.SIGPROD.app.dto.ProjectDto;
import com.SIGPROD.app.model.Project;
import com.SIGPROD.app.model.ProjectStatus;
import com.SIGPROD.app.repository.ProjectRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjectService {

    private static final Logger log = LoggerFactory.getLogger(ProjectService.class);

    private final ProjectRepository projectRepository;
    private final AuditService auditService;

    @Autowired
    public ProjectService(ProjectRepository projectRepository, AuditService auditService) {
        this.projectRepository = projectRepository;
        this.auditService = auditService;
    }

    public Project create(ProjectDto dto, String creadoPorId) {
        Project project = new Project();
        project.setNombre(dto.getNombre());
        project.setDescripcion(dto.getDescripcion());
        project.setCliente(dto.getCliente());
        project.setFechaInicio(dto.getFechaInicio());
        project.setFechaFin(dto.getFechaFin());
        project.setPresupuesto(dto.getPresupuesto());
        project.setMetodologia(dto.getMetodologia());
        project.setEstado(dto.getEstado() != null ? dto.getEstado() : ProjectStatus.PLANIFICACION);
        project.setProductOwnerId(dto.getProductOwnerId());
        project.setProjectManagerId(dto.getProjectManagerId());
        project.setCreadoPorId(creadoPorId);
        Project saved = projectRepository.save(project);
        auditService.log("CREATE", "Project", saved.getId(), "Proyecto creado: " + saved.getNombre());
        return saved;
    }

    public List<Project> findAll() {
        return projectRepository.findAll();
    }

    public Optional<Project> findById(String id) {
        return projectRepository.findById(id);
    }

    public List<Project> findByStatus(ProjectStatus status) {
        return projectRepository.findByEstado(status);
    }

    public List<Project> findActiveProjects() {
        return projectRepository.findByEstado(ProjectStatus.ACTIVO);
    }

    public List<Project> findProjectsForUser(String userId) {
        List<Project> owned = projectRepository.findByProductOwnerId(userId);
        List<Project> managed = projectRepository.findByProjectManagerId(userId);
        List<Project> member = projectRepository.findByMiembrosIdsContaining(userId);
        List<Project> created = projectRepository.findByCreadoPorId(userId);

        // Merge without duplicates
        java.util.Set<String> seen = new java.util.HashSet<>();
        List<Project> all = new java.util.ArrayList<>();
        for (Project p : owned)   { if (seen.add(p.getId())) all.add(p); }
        for (Project p : managed) { if (seen.add(p.getId())) all.add(p); }
        for (Project p : member)  { if (seen.add(p.getId())) all.add(p); }
        for (Project p : created) { if (seen.add(p.getId())) all.add(p); }
        return all;
    }

    public Project update(String id, ProjectDto dto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado: " + id));
        project.setNombre(dto.getNombre());
        project.setDescripcion(dto.getDescripcion());
        project.setCliente(dto.getCliente());
        project.setFechaInicio(dto.getFechaInicio());
        project.setFechaFin(dto.getFechaFin());
        project.setPresupuesto(dto.getPresupuesto());
        project.setMetodologia(dto.getMetodologia());
        project.setProductOwnerId(dto.getProductOwnerId());
        project.setProjectManagerId(dto.getProjectManagerId());
        if (dto.getEstado() != null) {
            project.setEstado(dto.getEstado());
        }
        Project saved = projectRepository.save(project);
        auditService.log("UPDATE", "Project", id, "Proyecto actualizado: " + saved.getNombre());
        return saved;
    }

    public void updateStatus(String id, ProjectStatus status) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado: " + id));
        project.setEstado(status);
        projectRepository.save(project);
        auditService.log("UPDATE", "Project", id, "Estado cambiado a: " + status);
    }

    public void delete(String id) {
        projectRepository.deleteById(id);
        auditService.log("DELETE", "Project", id, "Proyecto eliminado");
    }

    public long count() {
        return projectRepository.count();
    }

    public long countByStatus(ProjectStatus status) {
        return projectRepository.findByEstado(status).size();
    }
}
