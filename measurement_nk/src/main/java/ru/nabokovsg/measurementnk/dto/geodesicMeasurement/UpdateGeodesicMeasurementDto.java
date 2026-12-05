package ru.nabokovsg.measurementnk.dto.geodesicMeasurement;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Данные для добавления результатов измерений в одном месте проведения геодезии(нивелирования)")
public class UpdateGeodesicMeasurementDto {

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
    @Schema(description = "Номер места проведения измерения")
    @NotNull(message = "numberMeasurementLocation should not be null")
    @Positive(message = "numberMeasurementLocation can only be positive")
    private Integer placeMeasurement;
    @Schema(description = "Измеренное значение высоты по реперу")
    private Integer referencePoint;
    @Schema(description = "Измеренное значение высоты по контрольной точке")
    @NotNull(message = "controlPointValue should not be null")
    @Positive(message = "controlPointValue can only be positive")
    private Integer controlPoint;
    @Schema(description = "Значение высоты, измеренное после смены положения прибора")
    private Integer transition;
    @Schema(description = "Наличие теплоносителя")
    @NotNull(message = "withHeatCarrier should not be null")
    private Boolean withHeatCarrier;
    @Schema(description = "Состояние оборудования: true=новое,  false=старое")
    @NotNull(message = "condition should not be null")
    private Boolean condition;
}