package org.nrg.xnat.enums;

public enum Handedness {
    RIGHT ("right"),
    LEFT ("left"),
    AMBIDEXTROUS ("ambidextrous"),
    UNKNOWN ("unknown");

    private final String name;

    Handedness(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
