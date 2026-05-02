package com.SIGPROD.app.model;

public enum RequirementStatus {
    BORRADOR("Borrador"),
    EN_REVISION("En Revisión"),
    APROBADO("Aprobado"),
    RECHAZADO("Rechazado"),
    IMPLEMENTADO("Implementado"),
    OBSOLETO("Obsoleto");

    private final String displayName;

    RequirementStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
