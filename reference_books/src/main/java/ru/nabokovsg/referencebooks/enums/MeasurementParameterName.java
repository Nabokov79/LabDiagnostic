package ru.nabokovsg.referencebooks.enums;

import java.util.Optional;

public enum MeasurementParameterName {

    LENGTH("длина"),
    WIDTH("ширина"),
    HEIGHT("высота"),
    DEPTH("глубина"),
    DIAMETER("диаметр"),
    AREA("площадь"),
    THICKNESS("толщина"),
    QUANTITY("количество");

    public final String label;

    MeasurementParameterName(String label) {
        this.label = label;
    }

    public static Optional<MeasurementParameterName> from(String name) {
        for (MeasurementParameterName type : values()) {
            if (type.name().equalsIgnoreCase(name)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
}