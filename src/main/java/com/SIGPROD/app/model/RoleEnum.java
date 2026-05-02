package com.SIGPROD.app.model;

public enum RoleEnum {
    ADMIN("Administrador"),
    PRODUCT_OWNER("Product Owner"),
    PROJECT_MANAGER("Project Manager / Scrum Master"),
    ANALYST("Analista de Negocio"),
    ARCHITECT("Arquitecto de Software"),
    UI_UX_DESIGNER("Diseñador UI/UX"),
    FRONTEND_DEV("Desarrollador Frontend"),
    BACKEND_DEV("Desarrollador Backend"),
    QA_ENGINEER("QA Engineer"),
    DEVOPS_ENGINEER("DevOps Engineer");

    private final String displayName;

    RoleEnum(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
