package com.SIGPROD.app.model;

public enum TaskStatus {
    TODO("Por Hacer"),
    IN_PROGRESS("En Progreso"),
    CODE_REVIEW("Revisión de Código"),
    TESTING("En Pruebas"),
    DONE("Completado"),
    BLOCKED("Bloqueado");

    private final String displayName;

    TaskStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
