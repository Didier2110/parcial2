package com.SIGPROD.app.model;

public enum ModuloSistema {
    PROYECTOS("Gestión de Proyectos"),
    TAREAS("Gestión de Tareas"),
    HISTORIAS_USUARIO("Historias de Usuario"),
    REQUISITOS("Gestión de Requisitos"),
    USUARIOS("Administración de Usuarios"),
    REPORTES("Reportes y Análisis"),
    SPRINTS("Gestión de Sprints"),
    DASHBOARD("Dashboard y Métricas"),
    AUDITORIA("Auditoría y Seguridad"),
    NOTIFICACIONES("Sistema de Notificaciones");

    private final String displayName;

    ModuloSistema(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
