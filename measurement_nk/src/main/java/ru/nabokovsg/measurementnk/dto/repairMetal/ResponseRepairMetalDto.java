package ru.nabokovsg.measurementnk.dto.repairMetal;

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
@Schema(description = "Данные о ремонте элемента(подэлемента) оборудования")
public class ResponseRepairMetalDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Дата диагностиагностики")
    private LocalDate diagnosticDate;
    @Schema(description = "Идентификатор единицы оборудования")
    private Long equipmentUnitId;
    @Schema(description = "Идентификатор элемента единицы оборудования")
    private Long elementId;
    @Schema(description = "Идентификатор подэлемента элемента оборудования")
    private Long subElementId;
    @Schema(description = "Наименование ремонта")
    private String name;
    @Schema(description = "Измеренные размеры дефекта")
    private List<ResponseMeasurementParametersDto> measurementParameters;
}