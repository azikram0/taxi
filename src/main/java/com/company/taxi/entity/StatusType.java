package com.company.taxi.entity;

import io.jmix.core.metamodel.datatype.EnumClass;

import org.springframework.lang.Nullable;


public enum StatusType implements EnumClass<String> {

    CAR_SEARCH("CAR_SEARCH"),
    WAITING_CAR("WAITING_CAR"),
    WAITING_PASSENGER("WAITING_PASSENGER"),
    ON_WAY("ON_WAY"),
    CANCELLED("CANCELLED"),
    COMPLITED("COMPLITED");

    private final String id;

    StatusType(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static StatusType fromId(String id) {
        for (StatusType at : StatusType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}