package ru.nabokovsg.measurementnk.dto.residualThickness;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения результата измерения толщины стенки")
public class UpdateResidualThicknessDto {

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
    @Schema(description = "Минимальное измеренное значение")
    @NotNull(message = "minThickness should not be null")
    @Positive(message = "minThickness can only be positive")
    private Float minThickness;
    @Schema(description = "Максимальное измеренное значение")
    @NotNull(message = "maxThickness should not be null")
    @Positive(message = "maxThickness can only be positive")
    private Float maxThickness;
}