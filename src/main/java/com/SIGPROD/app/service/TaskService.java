package com.SIGPROD.app.service;

import com.SIGPROD.app.model.Task;
import com.SIGPROD.app.model.TaskStatus;
import com.SIGPROD.app.model.TaskType;
import com.SIGPROD.app.repository.TaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private static final Logger log = LoggerFactory.getLogger(TaskService.class);

    private final TaskRepository taskRepository;
    private final AuditService auditService;

    @Autowired
    public TaskService(TaskRepository taskRepository, AuditService auditService) {
        this.taskRepository = taskRepository;
        this.auditService = auditService;
    }

    public Task create(Task task) {
        Task saved = taskRepository.save(task);
        auditService.log("CREATE", "Task", saved.getId(), "Tarea creada: " + saved.getTitulo());
        return saved;
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Optional<Task> findById(String id) {
        return taskRepository.findById(id);
    }

    public List<Task> findByProject(String proyectoId) {
        return taskRepository.findByProyectoId(proyectoId);
    }

    public List<Task> findByAssignee(String userId) {
        return taskRepository.findByAsignadoAId(userId);
    }

    public List<Task> findByProjectAndType(String proyectoId, TaskType tipo) {
        return taskRepository.findByProyectoIdAndTipo(proyectoId, tipo);
    }

    public Task update(String id, Task updated) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada: " + id));
        existing.setTitulo(updated.getTitulo());
        existing.setDescripcion(updated.getDescripcion());
        existing.setTipo(updated.getTipo());
        existing.setEstado(updated.getEstado());
        existing.setPrioridad(updated.getPrioridad());
        existing.setAsignadoAId(updated.getAsignadoAId());
        existing.setAsignadoANombre(updated.getAsignadoANombre());
        existing.setHorasEstimadas(updated.getHorasEstimadas());
        existing.setHorasReales(updated.getHorasReales());
        existing.setFechaLimite(updated.getFechaLimite());
        existing.setCriteriosAceptacion(updated.getCriteriosAceptacion());
        Task saved = taskRepository.save(existing);
        auditService.log("UPDATE", "Task", id, "Tarea actualizada: " + saved.getTitulo());
        return saved;
    }

    public void updateStatus(String id, TaskStatus status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada: " + id));
        task.setEstado(status);
        taskRepository.save(task);
        auditService.log("UPDATE", "Task", id, "Estado cambiado a: " + status);
    }

    public void delete(String id) {
        taskRepository.deleteById(id);
        auditService.log("DELETE", "Task", id, "Tarea eliminada");
    }

    public long countByProject(String proyectoId) {
        return taskRepository.findByProyectoId(proyectoId).size();
    }

    public long countByProjectAndStatus(String proyectoId, TaskStatus status) {
        return taskRepository.countByProyectoIdAndEstado(proyectoId, status);
    }
}
