package ru.nabokovsg.referencebooks.dto.documentProtocolBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.referencebooks.enums.MeasurementType;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения сведений в шаблоне протокола")
public class UpdateDiagnosticsProtocolBookDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Идентификатор раздела документа")
    @NotNull(message = "section id should not be null")
    @Positive(message = "section id can only be positive")
    private Long sectionId;
    @Schema(description = "Номер протокола")
    @NotNull(message = "number should not be null")
    @Positive(message = "number can only be positive")
    private Integer number;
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
    @Schema(description = "Тип измерений")
    @NotNull(message = "measurement type should not be null")
    @NotBlank(message = "measurement type should not be blank")
    private MeasurementType measurement;
}