package com.SIGPROD.app.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "tasks")
public class Task {

    @Id
    private String id;

    private String proyectoId;
    private String historiaId;

    @NotBlank(message = "El título de la tarea es requerido")
    private String titulo;

    private String descripcion;

    private TaskType tipo = TaskType.GENERAL;

    private String asignadoAId;
    private String asignadoANombre;

    private Integer horasEstimadas;
    private Integer horasReales;

    private TaskStatus estado = TaskStatus.TODO;

    private Priority prioridad = Priority.MEDIA;

    private LocalDate fechaLimite;

    private String criteriosAceptacion;
    private String comentarios;

    private String creadoPorId;

    @CreatedDate
    private LocalDateTime fechaCreacion;

    @LastModifiedDate
    private LocalDateTime fechaActualizacion;

    public Task() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProyectoId() { return proyectoId; }
    public void setProyectoId(String proyectoId) { this.proyectoId = proyectoId; }

    public String getHistoriaId() { return historiaId; }
    public void setHistoriaId(String historiaId) { this.historiaId = historiaId; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public TaskType getTipo() { return tipo; }
    public void setTipo(TaskType tipo) { this.tipo = tipo; }

    public String getAsignadoAId() { return asignadoAId; }
    public void setAsignadoAId(String asignadoAId) { this.asignadoAId = asignadoAId; }

    public String getAsignadoANombre() { return asignadoANombre; }
    public void setAsignadoANombre(String asignadoANombre) { this.asignadoANombre = asignadoANombre; }

    public Integer getHorasEstimadas() { return horasEstimadas; }
    public void setHorasEstimadas(Integer horasEstimadas) { this.horasEstimadas = horasEstimadas; }

    public Integer getHorasReales() { return horasReales; }
    public void setHorasReales(Integer horasReales) { this.horasReales = horasReales; }

    public TaskStatus getEstado() { return estado; }
    public void setEstado(TaskStatus estado) { this.estado = estado; }

    public Priority getPrioridad() { return prioridad; }
    public void setPrioridad(Priority prioridad) { this.prioridad = prioridad; }

    public LocalDate getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDate fechaLimite) { this.fechaLimite = fechaLimite; }

    public String getCriteriosAceptacion() { return criteriosAceptacion; }
    public void setCriteriosAceptacion(String criteriosAceptacion) { this.criteriosAceptacion = criteriosAceptacion; }

    public String getComentarios() { return comentarios; }
    public void setComentarios(String comentarios) { this.comentarios = comentarios; }

    public String getCreadoPorId() { return creadoPorId; }
    public void setCreadoPorId(String creadoPorId) { this.creadoPorId = creadoPorId; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
}
