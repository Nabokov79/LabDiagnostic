package ru.nabokovsg.measurementnk.dto.repairMetal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.measurementnk.dto.measurementParameters.NewMeasurementParametersDto;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для добавления информации о ремонте элемента(подэлемента) оборудования")
public class NewRepairMetalDto {

    @Schema(description = "Дата диагностики")
    @NotNull(message = "diagnostic date should not be null")
    private LocalDate diagnosticDate;
    @Schema(description = "Идентификатор единицы оборудования")
    @NotNull(message = "equipmentUnit id should not be null")
    @Positive(message = "equipmentUnit id can only be positive")
    private Long equipmentUnitId;
    @Schema(description = "Идентификатор элемента единицы оборудования")
    @NotNull(message = "element id should not be null")
    @Positive(message = "element id can only be positive")
    private Long elementId;
    @Schema(description = "Идентификатор первого подэлемента элемента оборудования")
    @Positive(message = "subElement id can only be positive")
    private Long subElementId;
    @Schema(description = "Идентификатор типа ремонта")
    @NotNull(message = "repair id should not be null")
    @Positive(message = "repair id can only be positive")
    private Long repairId;
    @Schema(description = "Измеренные размеры дефекта")
    private List<NewMeasurementParametersDto> measurementParameters;
}