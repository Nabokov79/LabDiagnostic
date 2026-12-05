package ru.nabokovsg.measurementnk.dto.residualThickness;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные результата измерения толщины стенки")
public class ResponseResidualThicknessDto {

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
    @Schema(description = "Минимальное измеренное значение")
    private Float minThickness;
    @Schema(description = "Максимальное измеренное значение")
    private Float maxThickness;
    @Schema(description = "Остаточная толщина")
    private Float residualThickness;
    @Schema(description = "Утонение")
    private Float thinning;
    @Schema(description = "Архивная запись")
    private Boolean archival;
}