package com.bms.enums;

import lombok.Getter;

@Getter
public enum OrganisationSize {
    SMALL((short) 1),
    MID((short) 2),
    LARGE((short) 3);

    private final short code;

    OrganisationSize(short code) {
        this.code = code;
    }

    public static OrganisationSize fromCode(short code) {
        for (OrganisationSize size : values()) {
            if (size.code == code) {
                return size;
            }
        }
        throw new IllegalArgumentException("Unknown organisation size: " + code);
    }
}