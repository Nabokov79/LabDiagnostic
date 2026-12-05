package ru.nabokovsg.measurementnk.dto.ultrasonicInspectionWelded;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения результата(дефекта) УЗК сварного соединения")
public class UpdateUltrasonicInspectionWeldedDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Дата диагностики")
    @NotNull(message = "diagnostic date should not be null")
    private LocalDate diagnosticDate;
    @Schema(description = "Идентификатор единицы оборудования")
    @NotNull(message = "equipmentUnit id should not be null")
    @Positive(message = "equipmentUnit id can only be positive")
    private Long equipmentUnitId;
    @Schema(description = "Идентификатор первого элемента единицы оборудования")
    @NotNull(message = "first element id should not be null")
    @Positive(message = "first element id can only be positive")
    private Long firstElementId;
    @Schema(description = "Идентификатор первого подэлемента элемента оборудования")
    @Positive(message = "first subElement id can only be positive")
    private Long firstSubElementId;
    @Schema(description = "Идентификатор второго элемента единицы оборудования")
    @NotNull(message = "second element id should not be null")
    @Positive(message = "second element id can only be positive")
    private Long secondElementId;
    @Schema(description = "Идентификатор второго подэлемента элемента оборудования")
    @Positive(message = "second subElement id can only be positive")
    private Long secondSubElementId;
    @Schema(description = "Дефекты не зафиксированы")
    @NotNull(message = "noDefect should not be null")
    private Boolean noDefectRecorded;
    @Schema(description = "Начало координат в часах")
    @NotNull(message = "startCoordinateHours should not be null")
    @Positive(message = "startCoordinateHours can only be positive")
    private Integer startCoordinateHours;
    @Schema(description = "Начало координат в минутах")
    @Positive(message = "startCoordinateMinutes can only be positive")
    private Integer startCoordinateMinutes;
    @Schema(description = "Конец координат в часах")
    @Positive(message = "endCoordinateHours can only be positive")
    private Integer endCoordinateHours;
    @Schema(description = "Конец координат в минутах")
    @Positive(message = "endCoordinateMinutes can only be positive")
    private Integer endCoordinateMinutes;
    @Schema(description = "Начало координат в миллиметрах")
    @Positive(message = "startCoordinateMM can only be positive")
    private Integer startCoordinateMM;
    @Schema(description = "Конец координат в миллиметрах")
    @Positive(message = "endCoordinateMM can only be positive")
    private Integer endCoordinateMM;
    @Schema(description = "Амплитуда сигнала")
    @Positive(message = "amplitude can only be positive")
    private Integer amplitude;
    @Schema(description = "Объемная несплошность")
    @NotNull(message = "threeDdimensional should not be null")
    private Boolean threeDimensional;
    @Schema(description = "Плоская несплошность")
    @NotNull(message = "flat should not be null")
    private Boolean flat;
    @Schema(description = "Наклонная несплошность")
    @NotNull(message = "oblique should not be null")
    private Boolean oblique;
    @Schema(description = "Поперечная несплошность")
    @NotNull(message = "transverse should not be null")
    private Boolean transverse;
    @Schema(description = "Номер сварного соединения")
    @NotNull(message = "weldJointNumber should not be null")
    @Positive(message = "weldJointNumber can only be positive")
    private Integer weldJointNumber;
}