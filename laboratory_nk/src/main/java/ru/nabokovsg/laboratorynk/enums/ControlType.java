package ru.nabokovsg.laboratorynk.enums;

import java.util.Optional;

public enum ControlType {

    VDI("ВИК"),
    UI("УЗК"),
    UTM("УЗТ"),
    GM("Геодезические измерения"),
    HM("Измерение твердости");

    public final String label;

    ControlType(String label) {
        this.label = label;
    }

    public static Optional<ControlType > from(String controlType) {
        for (ControlType type : values()) {
            if (type.name().equalsIgnoreCase(controlType)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
}