package org.nrg.xnat.enums;

import org.apache.commons.lang3.StringUtils;

public enum Accessibility {
    PUBLIC ("public"),
    PROTECTED ("protected"),
    PRIVATE ("private");

    private final String name;

    Accessibility(String name) {
        this.name = name;
    }

    public static Accessibility get(String value) {
        for (Accessibility accessibility : values()) {
            if (StringUtils.equalsIgnoreCase(accessibility.name, value)) return accessibility;
        }
        return null;
    }

    @Override
    public String toString() {
        return name;
    }
}
