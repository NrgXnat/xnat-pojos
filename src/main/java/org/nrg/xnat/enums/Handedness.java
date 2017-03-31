package org.nrg.xnat.enums;

import org.apache.commons.lang3.StringUtils;

public enum Handedness {
    RIGHT ("right"),
    LEFT ("left"),
    AMBIDEXTROUS ("ambidextrous"),
    UNKNOWN ("unknown");

    private final String name;

    Handedness(String name) {
        this.name = name;
    }

    public static Handedness get(String value) {
        for (Handedness handedness : values()) {
            if (StringUtils.equalsIgnoreCase(handedness.name, value)) return handedness;
        }
        return null;
    }

    @Override
    public String toString() {
        return name;
    }
}
