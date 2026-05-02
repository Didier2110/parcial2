package com.SIGPROD.app.model;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "user_stories")
public class UserStory {

    @Id
    private String id;

    private String proyectoId;
    private String sprintId;

    private String titulo;
    private String narrativa;
    private String comoRol;
    private String quiero;
    private String para;

    private MoscowPriority prioridadMoscow = MoscowPriority.SHOULD;

    private Integer estimacionPuntos;
    private Integer valorNegocio;

    private UserStoryStatus estado = UserStoryStatus.BACKLOG;

    private String criteriosAceptacion;
    private String observaciones;

    private String creadoPorId;

    @CreatedDate
    private LocalDateTime fechaCreacion;

    @LastModifiedDate
    private LocalDateTime fechaActualizacion;

    public UserStory() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProyectoId() { return proyectoId; }
    public void setProyectoId(String proyectoId) { this.proyectoId = proyectoId; }

    public String getSprintId() { return sprintId; }
    public void setSprintId(String sprintId) { this.sprintId = sprintId; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getNarrativa() { return narrativa; }
    public void setNarrativa(String narrativa) { this.narrativa = narrativa; }

    public String getComoRol() { return comoRol; }
    public void setComoRol(String comoRol) { this.comoRol = comoRol; }

    public String getQuiero() { return quiero; }
    public void setQuiero(String quiero) { this.quiero = quiero; }

    public String getPara() { return para; }
    public void setPara(String para) { this.para = para; }

    public MoscowPriority getPrioridadMoscow() { return prioridadMoscow; }
    public void setPrioridadMoscow(MoscowPriority prioridadMoscow) { this.prioridadMoscow = prioridadMoscow; }

    public Integer getEstimacionPuntos() { return estimacionPuntos; }
    public void setEstimacionPuntos(Integer estimacionPuntos) { this.estimacionPuntos = estimacionPuntos; }

    public Integer getValorNegocio() { return valorNegocio; }
    public void setValorNegocio(Integer valorNegocio) { this.valorNegocio = valorNegocio; }

    public UserStoryStatus getEstado() { return estado; }
    public void setEstado(UserStoryStatus estado) { this.estado = estado; }

    public String getCriteriosAceptacion() { return criteriosAceptacion; }
    public void setCriteriosAceptacion(String criteriosAceptacion) { this.criteriosAceptacion = criteriosAceptacion; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getCreadoPorId() { return creadoPorId; }
    public void setCreadoPorId(String creadoPorId) { this.creadoPorId = creadoPorId; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

    public String getNarrativaCompleta() {
        if (comoRol != null && quiero != null && para != null) {
            return "Como " + comoRol + ", quiero " + quiero + ", para " + para;
        }
        return narrativa != null ? narrativa : titulo;
    }
}
