package org.nrg.xnat.enums;

import org.apache.commons.lang3.StringUtils;

public enum Gender {
    MALE ("male"),
    FEMALE ("female"),
    UNKNOWN ("unknown");

    private final String name;

    Gender(String name) {
        this.name = name;
    }

    public static Gender get(String value) {
        for (Gender gender : values()) {
            if (StringUtils.equalsIgnoreCase(gender.name, value)) return gender;
        }
        return null;
    }

    @Override
    public String toString() {
        return name;
    }
}
