package ru.nabokovsg.referencebooks.dto.diagnosticsDocumentsBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.referencebooks.enums.DocumentType;
import ru.nabokovsg.referencebooks.enums.MeasurementType;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения сведений в шаблоне документа")
public class UpdateDiagnosticsDocumentsBookDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Наименование документа")
    @NotNull(message = "document name should not be null")
    @NotBlank(message = "document name should not be blank")
    @Max(value = 30, message = "document name can't be more than 30")
    private String name;
    @Schema(description = "Заголовок документа")
    @NotNull(message = "document title should not be null")
    @NotBlank(message = "document title should not be blank")
    @Max(value = 120, message = "document title can't be more than 120")
    private String title;
    @Schema(description = "Тип документа")
    @NotNull(message = "document type should not be null")
    @NotBlank(message = "document type should not be blank")
    private DocumentType type;
    @Schema(description = "Тип измерений")
    @NotNull(message = "measurement type should not be null")
    @NotBlank(message = "measurement type should not be blank")
    private MeasurementType measurement;
}