package com.SIGPROD.app.repository;

import com.SIGPROD.app.model.UserStory;
import com.SIGPROD.app.model.UserStoryStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserStoryRepository extends MongoRepository<UserStory, String> {
    List<UserStory> findByProyectoId(String proyectoId);
    List<UserStory> findByProyectoIdAndEstado(String proyectoId, UserStoryStatus estado);
    List<UserStory> findBySprintId(String sprintId);
    long countByProyectoId(String proyectoId);
    long countByProyectoIdAndEstado(String proyectoId, UserStoryStatus estado);
}
