package org.nrg.xnat.enums;

public enum Gender {
    MALE ("male"),
    FEMALE ("female"),
    UNKNOWN ("unknown");

    private final String name;

    Gender(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
