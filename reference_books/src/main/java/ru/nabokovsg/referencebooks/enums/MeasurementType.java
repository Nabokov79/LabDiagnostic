package ru.nabokovsg.referencebooks.enums;

import java.util.Optional;

public enum MeasurementType {

    DEFECTS_METAL("Дефекты основного металла"),
    DEFECTS_WELDED("Дефекты сварного соединения"),
    UI_THICKNESS("Ультразвуковая толщинометрия"),
    ULTRASONIC_CONTROL("Ультразвуковой контроль"),
    HARDNESS_TESTING("Твердометрия"),
    MEASUREMENTS_REFERENCE("Измерения по реперам"),
    MEASUREMENT_CONTROL("Измерения по контрольным точкам"),
    MEASUREMENT_ADJACENT("Измерения соседних точек"),
    MEASUREMENT_OPPOSITE("Измерение противоположных точек"),
    ELEMENT_REPAIR("Ремонты элементов(подэлементов)"),
    VISUAL_CONTROL("Визуальный контроль(осмотр)");

    public final String label;

    MeasurementType(String label) {
        this.label = label;
    }

    public static Optional<MeasurementType> from(String measurementsType) {
        for (MeasurementType type : values()) {
            if (type.name().equalsIgnoreCase(measurementsType)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
}