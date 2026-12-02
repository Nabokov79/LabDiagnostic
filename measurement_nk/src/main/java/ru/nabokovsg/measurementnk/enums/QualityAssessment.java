package ru.nabokovsg.measurementnk.enums;

import java.util.Optional;

public enum QualityAssessment {

    SATISFACTORY("Удовл."),
    NOT_SATISFACTORY("Не удовл.");

    public final String label;

    QualityAssessment(String label) {
        this.label = label;
    }

    public static Optional<QualityAssessment > from(String name) {
        for (QualityAssessment type : values()) {
            if (type.name().equalsIgnoreCase(name)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
}