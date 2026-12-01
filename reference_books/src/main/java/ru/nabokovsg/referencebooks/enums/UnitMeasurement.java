package ru.nabokovsg.referencebooks.enums;

import java.util.Optional;

public enum UnitMeasurement {

    MM( "мм"),
    M_2("м2"),
    MM_2("мм2"),
    PIECES("шт"),
    NOT(" ");

    public final String label;

    UnitMeasurement(String label) {
        this.label = label;
    }

    public static Optional<UnitMeasurement> from(String unitMeasurement) {
        for (UnitMeasurement type : values()) {
            if (type.name().equalsIgnoreCase(unitMeasurement)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
}