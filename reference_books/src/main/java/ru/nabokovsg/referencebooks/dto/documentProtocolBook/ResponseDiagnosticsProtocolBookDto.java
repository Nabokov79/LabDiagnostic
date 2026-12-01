package ru.nabokovsg.referencebooks.dto.documentProtocolBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.referencebooks.enums.MeasurementType;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные шаблона протокола")
public class ResponseDiagnosticsProtocolBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Идентификатор раздела документа")
    private Long sectionId;
    @Schema(description = "Номер протокола")
    private Integer number;
    @Schema(description = "Наименование документа")
    private String name;
    @Schema(description = "Заголовок документа")
    private String title;
    @Schema(description = "Тип измерений")
    private MeasurementType measurement;
}