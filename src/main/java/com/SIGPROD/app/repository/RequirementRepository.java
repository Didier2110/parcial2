package com.SIGPROD.app.repository;

import com.SIGPROD.app.model.Requirement;
import com.SIGPROD.app.model.RequirementStatus;
import com.SIGPROD.app.model.RequirementType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RequirementRepository extends MongoRepository<Requirement, String> {
    List<Requirement> findByProyectoId(String proyectoId);
    List<Requirement> findByProyectoIdAndTipo(String proyectoId, RequirementType tipo);
    List<Requirement> findByProyectoIdAndEstado(String proyectoId, RequirementStatus estado);
    Optional<Requirement> findByProyectoIdAndCodigo(String proyectoId, String codigo);
    long countByProyectoId(String proyectoId);
}
