package ru.nabokovsg.referencebooks.dto.diagnosticsBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения вида диагностики")
public class UpdateDiagnosisLibraryDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Идентификатор типа оборудования")
    @NotNull(message = "equipment id should not be null")
    @Positive(message = "equipment id can only be positive")
    private Long equipmentId;
    @Schema(description = "Наименование диагностики")
    @NotNull(message = "diagnosis name should not be null")
    @NotBlank(message = "diagnosis name should not be blank")
    @Max(value = 120, message = "diagnosis name can't be more than 120")
    private String name;
    @Schema(description = "Типы выполняемых измерений при диагностики")
    @NotNull(message = "measurements should not be null")
    @NotEmpty(message = "measurements should not be empty")
    private List<String> measurements;
}