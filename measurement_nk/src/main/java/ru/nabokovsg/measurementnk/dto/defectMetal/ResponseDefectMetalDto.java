package ru.nabokovsg.measurementnk.dto.defectMetal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.measurementnk.dto.measurementParameters.ResponseMeasurementParametersDto;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные о дефекте металла")
public class ResponseDefectMetalDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Дата диагностики")
    private LocalDate diagnosticDate;
    @Schema(description = "Идентификатор единицы оборудования")
    private Long equipmentUnitId;
    @Schema(description = "Идентификатор элемента единицы оборудования")
    private Long elementId;
    @Schema(description = "Идентификатор первого подэлемента элемента оборудования")
    private Long subElementId;
    @Schema(description = "Идентификатор дефекта")
    private Long defectId;
    @Schema(description = "Измеренные размеры дефекта")
    private List<ResponseMeasurementParametersDto> measurementParameters;
    @Schema(description = "Архивная запись")
    private Boolean archival;
}