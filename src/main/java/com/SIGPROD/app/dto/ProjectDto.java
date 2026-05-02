package com.SIGPROD.app.dto;

import com.SIGPROD.app.model.ProjectStatus;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class ProjectDto {

    @NotBlank(message = "El nombre del proyecto es requerido")
    private String nombre;

    private String descripcion;
    private String cliente;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Double presupuesto;
    private String metodologia;
    private ProjectStatus estado;
    private String productOwnerId;
    private String projectManagerId;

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
}
