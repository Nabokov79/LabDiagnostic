package ru.nabokovsg.referencebooks.enums;

import java.util.Optional;

public enum SubsectionsData {

    DOCUMENT,
    METHODOLOGICAL,
    REGULATORY,
    ORGANIZATION,
    EMPLOYEE_ASSESSMENT,
    MEASURING_TOOL,
    CONCLUSION,
    PRODUCTION_SITE,
    EQUIPMENT;

    public static Optional<SubsectionsData> from(String subsectionsData) {
        for (SubsectionsData type : values()) {
            if (type.name().equalsIgnoreCase(subsectionsData)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
}