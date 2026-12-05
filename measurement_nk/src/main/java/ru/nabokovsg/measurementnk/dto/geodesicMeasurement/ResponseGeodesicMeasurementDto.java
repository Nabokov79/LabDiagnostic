package ru.nabokovsg.measurementnk.dto.geodesicMeasurement;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные результатов выполнения геодезии(нивелировании)")
public class ResponseGeodesicMeasurementDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Дата диагностики")
    private LocalDate diagnosticDate;
    @Schema(description = "Идентификатор единицы оборудования")
    private Long equipmentUnitId;
    @Schema(description = "Номер места проведения измерения")
    private Integer placeMeasurement;
    @Schema(description = "Измеренное значение высоты по реперу")
    private Integer referencePoint;
    @Schema(description = "Измеренное значение высоты по контрольной точке")
    private Integer controlPoint;
    @Schema(description = "Значение высоты, измеренное после смены положения прибора")
    private Integer transition;
    @Schema(description = "Наличие теплоносителя")
    private Boolean withHeatCarrier;
    @Schema(description = "Состояние оборудования: true=новое,  false=старое")
    private Boolean condition;
}