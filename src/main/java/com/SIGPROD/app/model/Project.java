package com.SIGPROD.app.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "projects")
public class Project {

    @Id
    private String id;

    @NotBlank(message = "El nombre del proyecto es requerido")
    private String nombre;

    private String descripcion;
    private String cliente;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;

    private Double presupuesto;
    private String metodologia;

    private ProjectStatus estado = ProjectStatus.PLANIFICACION;

    private String productOwnerId;
    private String projectManagerId;

    private List<String> miembrosIds = new ArrayList<>();

    private String creadoPorId;

    @CreatedDate
    private LocalDateTime fechaCreacion;

    @LastModifiedDate
    private LocalDateTime fechaActualizacion;

    public Project() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public Double getPresupuesto() { return presupuesto; }
    public void setPresupuesto(Double presupuesto) { this.presupuesto = presupuesto; }

    public String getMetodologia() { return metodologia; }
    public void setMetodologia(String metodologia) { this.metodologia = metodologia; }

    public ProjectStatus getEstado() { return estado; }
    public void setEstado(ProjectStatus estado) { this.estado = estado; }

    public String getProductOwnerId() { return productOwnerId; }
    public void setProductOwnerId(String productOwnerId) { this.productOwnerId = productOwnerId; }

    public String getProjectManagerId() { return projectManagerId; }
    public void setProjectManagerId(String projectManagerId) { this.projectManagerId = projectManagerId; }

    public List<String> getMiembrosIds() { return miembrosIds; }
    public void setMiembrosIds(List<String> miembrosIds) { this.miembrosIds = miembrosIds; }

    public String getCreadoPorId() { return creadoPorId; }
    public void setCreadoPorId(String creadoPorId) { this.creadoPorId = creadoPorId; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
}
