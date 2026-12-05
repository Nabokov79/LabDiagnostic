package ru.nabokovsg.measurementnk.dto.visualInspection;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные результата визуального контроля(осмотра)")
public class ResponseVisualInspectionDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Дата диагностики")
    private LocalDate diagnosticDate;
    @Schema(description = "Идентификатор единицы оборудования")
    private Long equipmentUnitId;
    @Schema(description = "Описание результата визуального контроля(осмотра)")
    private String resultDescription;
    @Schema(description = "Оценка качества")
    private String qualityAssessment;
    @Schema(description = "Архивная запись.")
    private Boolean archival;
}