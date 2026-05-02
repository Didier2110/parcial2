package com.SIGPROD.app.model;

public enum TaskType {
    FRONTEND("Frontend"),
    BACKEND("Backend"),
    QA("QA / Testing"),
    DEVOPS("DevOps"),
    ANALISIS("Análisis"),
    DISENO("Diseño UI/UX"),
    ARQUITECTURA("Arquitectura"),
    GENERAL("General");

    private final String displayName;

    TaskType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
