package ru.nabokovsg.measurementnk.dto.visualInspection;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Данные для изменения результата визуального контроля(осмотра)")
public class UpdateVisualInspectionDto {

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
    @Schema(description = "Описание результата визуального контроля(осмотра)")
    @NotNull(message = "resultDescription should not be null")
    @NotBlank(message = "resultDescription should not be blank")
    private String resultDescription;
}