package ru.nabokovsg.referencebooks.enums;

import java.util.Optional;

public enum TableColumnType {

    LINE_NUMBER("Порядковый номер строки"),
    ELEMENT_NAME("Наименование элемента(подэлемента)"),
    METAL_DEFECT("Описание дефекта основного металла"),
    DEFECT_WELDED("Описание дефекта сварного соединения"),
    REPAIR("Описание выполненного ремонта элемента(подэлемента)"),
    QUALITY_ASSESSMENT("Оценка качества"),
    DIMENSION("Типоразмер элемента(подэлемента)"),
    CORROSION_DEPTH("Глубина коррозии"),
    RESIDUAL_THICKNESS("Остаточная толщина стенки элемента(подэлемента)"),
    ALLOWABLE_VALUE("Допустимое значение дефекта/толщины стенки"),
    SEAT_NUMBER("Номер места измерения"),
    MEASUREMENT_RESULT("Результат измерения"),
    DEVIATION("Отклонение от горизонтали"),
    BASE_DISPLACEMENT("Осадка основания"),
    DATE("Дата"),
    THINNING("Утонение металла"),
    MEASUREMENT_ERROR("Погрешность измерения");

    public final String label;

    TableColumnType(String label) {
        this.label = label;
    }

    public static Optional<TableColumnType> from(String columnType) {
        for (TableColumnType type : values()) {
            if (type.name().equalsIgnoreCase(columnType)) {
                return Optional.of(type);
            }
        }
        return Optional.empty();
    }
}