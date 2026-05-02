package com.SIGPROD.app.model;

public enum ProjectStatus {
    PLANIFICACION("Planificación"),
    ACTIVO("Activo"),
    EN_PROGRESO("En Progreso"),
    PAUSADO("Pausado"),
    FINALIZADO("Finalizado"),
    CANCELADO("Cancelado");

    private final String displayName;

    ProjectStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
