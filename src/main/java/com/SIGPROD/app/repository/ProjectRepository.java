package com.SIGPROD.app.repository;

import com.SIGPROD.app.model.Project;
import com.SIGPROD.app.model.ProjectStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends MongoRepository<Project, String> {
    List<Project> findByEstado(ProjectStatus estado);
    List<Project> findByProductOwnerId(String productOwnerId);
    List<Project> findByProjectManagerId(String projectManagerId);
    List<Project> findByMiembrosIdsContaining(String userId);
    List<Project> findByCreadoPorId(String userId);
    List<Project> findByNombreContainingIgnoreCase(String nombre);
}
