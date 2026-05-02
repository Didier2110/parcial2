package com.SIGPROD.app.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "requirements")
public class Requirement {

    @Id
    private String id;

    private String proyectoId;

    @NotBlank(message = "El código del requisito es requerido")
    private String codigo;

    private RequirementType tipo = RequirementType.FUNCIONAL;

    private ModuloSistema modulo;

    @NotBlank(message = "El nombre del requisito es requerido")
    private String nombre;

    private String descripcion;

    private Priority prioridad = Priority.MEDIA;

    private RequirementStatus estado = RequirementStatus.BORRADOR;

    private Integer version = 1;

    private String analistaId;
    private String fuenteRequisito;
    private String criteriosAceptacion;

    private String creadoPorId;

    @CreatedDate
    private LocalDateTime fechaCreacion;

    @LastModifiedDate
    private LocalDateTime fechaActualizacion;

    public Requirement() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProyectoId() { return proyectoId; }
    public void setProyectoId(String proyectoId) { this.proyectoId = proyectoId; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public RequirementType getTipo() { return tipo; }
    public void setTipo(RequirementType tipo) { this.tipo = tipo; }

    public ModuloSistema getModulo() { return modulo; }
    public void setModulo(ModuloSistema modulo) { this.modulo = modulo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Priority getPrioridad() { return prioridad; }
    public void setPrioridad(Priority prioridad) { this.prioridad = prioridad; }

    public RequirementStatus getEstado() { return estado; }
    public void setEstado(RequirementStatus estado) { this.estado = estado; }

    public Integer getVersion() { return version; }
    public void setVersion(Integer version) { this.version = version; }

    public String getAnalistaId() { return analistaId; }
    public void setAnalistaId(String analistaId) { this.analistaId = analistaId; }

    public String getFuenteRequisito() { return fuenteRequisito; }
    public void setFuenteRequisito(String fuenteRequisito) { this.fuenteRequisito = fuenteRequisito; }

    public String getCriteriosAceptacion() { return criteriosAceptacion; }
    public void setCriteriosAceptacion(String criteriosAceptacion) { this.criteriosAceptacion = criteriosAceptacion; }

    public String getCreadoPorId() { return creadoPorId; }
    public void setCreadoPorId(String creadoPorId) { this.creadoPorId = creadoPorId; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
}
