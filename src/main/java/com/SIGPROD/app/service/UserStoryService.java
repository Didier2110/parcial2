package com.SIGPROD.app.service;

import com.SIGPROD.app.model.UserStory;
import com.SIGPROD.app.model.UserStoryStatus;
import com.SIGPROD.app.repository.UserStoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserStoryService {

    private static final Logger log = LoggerFactory.getLogger(UserStoryService.class);

    private final UserStoryRepository userStoryRepository;
    private final AuditService auditService;

    @Autowired
    public UserStoryService(UserStoryRepository userStoryRepository, AuditService auditService) {
        this.userStoryRepository = userStoryRepository;
        this.auditService = auditService;
    }

    public UserStory create(UserStory story) {
        UserStory saved = userStoryRepository.save(story);
        auditService.log("CREATE", "UserStory", saved.getId(),
                "Historia creada: " + saved.getTitulo());
        return saved;
    }

    public List<UserStory> findAll() {
        return userStoryRepository.findAll();
    }

    public Optional<UserStory> findById(String id) {
        return userStoryRepository.findById(id);
    }

    public List<UserStory> findByProject(String proyectoId) {
        return userStoryRepository.findByProyectoId(proyectoId);
    }

    public List<UserStory> findByProjectAndStatus(String proyectoId, UserStoryStatus status) {
        return userStoryRepository.findByProyectoIdAndEstado(proyectoId, status);
    }

    public List<UserStory> findPendingAcceptance(String proyectoId) {
        return userStoryRepository.findByProyectoIdAndEstado(proyectoId, UserStoryStatus.PARA_ACEPTACION);
    }

    public UserStory update(String id, UserStory updated) {
        UserStory existing = userStoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Historia no encontrada: " + id));
        existing.setTitulo(updated.getTitulo());
        existing.setNarrativa(updated.getNarrativa());
        existing.setComoRol(updated.getComoRol());
        existing.setQuiero(updated.getQuiero());
        existing.setPara(updated.getPara());
        existing.setPrioridadMoscow(updated.getPrioridadMoscow());
        existing.setEstimacionPuntos(updated.getEstimacionPuntos());
        existing.setValorNegocio(updated.getValorNegocio());
        existing.setEstado(updated.getEstado());
        existing.setCriteriosAceptacion(updated.getCriteriosAceptacion());
        UserStory saved = userStoryRepository.save(existing);
        auditService.log("UPDATE", "UserStory", id, "Historia actualizada: " + saved.getTitulo());
        return saved;
    }

    public void acceptStory(String id, String observaciones) {
        UserStory story = userStoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Historia no encontrada: " + id));
        story.setEstado(UserStoryStatus.ACEPTADO);
        story.setObservaciones(observaciones);
        userStoryRepository.save(story);
        auditService.log("UPDATE", "UserStory", id, "Historia ACEPTADA: " + story.getTitulo());
    }

    public void rejectStory(String id, String observaciones) {
        UserStory story = userStoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Historia no encontrada: " + id));
        story.setEstado(UserStoryStatus.RECHAZADO);
        story.setObservaciones(observaciones);
        userStoryRepository.save(story);
        auditService.log("UPDATE", "UserStory", id, "Historia RECHAZADA: " + story.getTitulo());
    }

    public void delete(String id) {
        userStoryRepository.deleteById(id);
        auditService.log("DELETE", "UserStory", id, "Historia eliminada");
    }

    public long countByProject(String proyectoId) {
        return userStoryRepository.countByProyectoId(proyectoId);
    }

    public long countByProjectAndStatus(String proyectoId, UserStoryStatus status) {
        return userStoryRepository.countByProyectoIdAndEstado(proyectoId, status);
    }
}
