package com.SIGPROD.app.repository;

import com.SIGPROD.app.model.Task;
import com.SIGPROD.app.model.TaskStatus;
import com.SIGPROD.app.model.TaskType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findByProyectoId(String proyectoId);
    List<Task> findByAsignadoAId(String userId);
    List<Task> findByProyectoIdAndEstado(String proyectoId, TaskStatus estado);
    List<Task> findByAsignadoAIdAndEstado(String userId, TaskStatus estado);
    List<Task> findByProyectoIdAndTipo(String proyectoId, TaskType tipo);
    long countByProyectoIdAndEstado(String proyectoId, TaskStatus estado);
}
