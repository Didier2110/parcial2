package com.SIGPROD.app.model;

public enum MoscowPriority {
    MUST("Must Have - Imprescindible"),
    SHOULD("Should Have - Importante"),
    COULD("Could Have - Deseable"),
    WONT("Won't Have - Descartado");

    private final String displayName;

    MoscowPriority(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
