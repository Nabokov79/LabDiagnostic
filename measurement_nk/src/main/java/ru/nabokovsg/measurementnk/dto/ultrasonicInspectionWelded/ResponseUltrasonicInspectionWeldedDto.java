package ru.nabokovsg.measurementnk.dto.ultrasonicInspectionWelded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные результата(дефекта) УЗК сварного соединения")
public class ResponseUltrasonicInspectionWeldedDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Дата диагностики")
    private LocalDate diagnosticDate;
    @Schema(description = "Идентификатор единицы оборудования")
    private Long equipmentUnitId;
    @Schema(description = "Идентификатор первого элемента единицы оборудования")
    private Long firstElementId;
    @Schema(description = "Идентификатор первого подэлемента элемента оборудования")
    private Long firstSubElementId;
    @Schema(description = "Идентификатор второго элемента единицы оборудования")
    private Long secondElementId;
    @Schema(description = "Идентификатор второго подэлемента элемента оборудования")
    private Long secondSubElementId;
    @Schema(description = "Дефекты не зафиксированы")
    private Boolean noDefectRecorded;
    @Schema(description = "Начало координат в часах")
    private Integer startCoordinateHours;
    @Schema(description = "Начало координат в минутах")
    private Integer startCoordinateMinutes;
    @Schema(description = "Конец координат в часах")
    private Integer endCoordinateHours;
    @Schema(description = "Конец координат в минутах")
    private Integer endCoordinateMinutes;
    @Schema(description = "Начало координат в миллиметрах")
    private Integer startCoordinateMM;
    @Schema(description = "Конец координат в миллиметрах")
    private Integer endCoordinateMM;
    @Schema(description = "Амплитуда сигнала")
    private Integer amplitude;
    @Schema(description = "Объемная несплошность")
    private Boolean threeDimensional;
    @Schema(description = "Плоская несплошность")
    private Boolean flat;
    @Schema(description = "Наклонная несплошность")
    private Boolean oblique;
    @Schema(description = "Поперечная несплошность")
    private Boolean transverse;
    @Schema(description = "Номер сварного соединения")
    private Integer weldJointNumber;
}