package ru.nabokovsg.referencebooks.dto.diagnosticsDocumentsBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.referencebooks.enums.DocumentType;
import ru.nabokovsg.referencebooks.enums.MeasurementType;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные шаблона документа")
public class ResponseDiagnosticsDocumentsBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Наименование документа")
    private String name;
    @Schema(description = "Заголовок документа")
    private String title;
    @Schema(description = "Тип документа")
    private DocumentType type;
    @Schema(description = "Тип измерений")
    private MeasurementType measurement;
}