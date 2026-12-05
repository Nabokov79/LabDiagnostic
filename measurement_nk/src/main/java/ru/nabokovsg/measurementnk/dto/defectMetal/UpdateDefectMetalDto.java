package ru.nabokovsg.measurementnk.dto.defectMetal;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.measurementnk.dto.measurementParameters.UpdateMeasurementParametersDto;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для добавления информации о дефекте металла")
public class UpdateDefectMetalDto {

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
    @Schema(description = "Идентификатор элемента единицы оборудования")
    @NotNull(message = "element id should not be null")
    @Positive(message = "element id can only be positive")
    private Long elementId;
    @Schema(description = "Идентификатор первого подэлемента элемента оборудования")
    @Positive(message = "subElement id can only be positive")
    private Long subElementId;
    @Schema(description = "Идентификатор дефекта")
    @NotNull(message = "defect id should not be null")
    @Positive(message = "defect id can only be positive")
    private Long defectId;
    @Schema(description = "Измеренные размеры дефекта")
    private List<UpdateMeasurementParametersDto> measurementParameters;
}