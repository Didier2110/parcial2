package com.SIGPROD.app.model;

public enum UserStoryStatus {
    BACKLOG("Backlog"),
    REFINADO("Refinado"),
    EN_SPRINT("En Sprint"),
    EN_DESARROLLO("En Desarrollo"),
    PARA_ACEPTACION("Para Aceptación"),
    ACEPTADO("Aceptado"),
    RECHAZADO("Rechazado");

    private final String displayName;

    UserStoryStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
