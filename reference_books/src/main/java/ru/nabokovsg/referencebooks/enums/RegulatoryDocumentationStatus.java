package ru.nabokovsg.referencebooks.enums;

import java.util.Optional;

public enum RegulatoryDocumentationStatus {

    ACTIVE("действующий"),
    NO_ACTIVE("не действующий");

    public final String label;

    RegulatoryDocumentationStatus(String label) {
        this.label = label;
    }

    public static Optional<RegulatoryDocumentationStatus> from(String documentStatus) {
        for (RegulatoryDocumentationStatus status : values()) {
            if (status.name().equalsIgnoreCase(documentStatus)) {
                return Optional.of(status);
            }
        }
        return Optional.empty();
    }
}