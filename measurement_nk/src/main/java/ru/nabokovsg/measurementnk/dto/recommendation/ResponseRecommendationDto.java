package ru.nabokovsg.measurementnk.dto.recommendation;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные о дефекте металла")
public class ResponseRecommendationDto {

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
    @Schema(description = "Рекомендация по ремонту элемента оборудования")
    private String recommendation;
}