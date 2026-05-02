package com.SIGPROD.app.model;

public enum RequirementType {
    FUNCIONAL("Funcional"),
    NO_FUNCIONAL("No Funcional"),
    RESTRICCION("Restricción"),
    CALIDAD("Calidad");

    private final String displayName;

    RequirementType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
