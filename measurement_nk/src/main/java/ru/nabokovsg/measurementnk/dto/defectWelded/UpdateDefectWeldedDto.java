package ru.nabokovsg.measurementnk.dto.defectWelded;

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
@Schema(description = "Данные для добавления информации о дефекте сварного соединения")
public class UpdateDefectWeldedDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Дата диагностиагностики")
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
    @Schema(description = "Идентификатор дефекта")
    @NotNull(message = "defect id should not be null")
    @Positive(message = "defect id can only be positive")
    private Long defectId;
    @Schema(description = "Номер сварного соединения")
    @NotNull(message = "weldJointNumber should not be null")
    @Positive(message = "weldJointNumber can only be positive")
    private Integer weldJointNumber;
    @Schema(description = "Измеренные размеры дефекта")
    private List<UpdateMeasurementParametersDto> measurementParameters;
}