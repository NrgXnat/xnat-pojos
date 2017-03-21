package org.nrg.xnat.enums;

public enum Accessibility {
    PUBLIC ("public"),
    PROTECTED ("protected"),
    PRIVATE ("private");

    private final String name;

    Accessibility(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
