package ru.nabokovsg.referencebooks.dto.regulatoryDocumentationBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные нормативно-технической документации")
public class ResponseRegulatoryDocumentationBookDto {

    @Schema(description = "Идентификатор")
    private long id;
    @Schema(description = "Тип документа")
    private String type;
    @Schema(description = "Номер документа")
    private String number;
    @Schema(description = "Наименование документа")
    @Max(value = 120, message = "name can't be more than 120")
    private String name;
    @Schema(description = "Область распространения документа")
    private String areaDistribution;
    @Schema(description = "Статус документа")
    private String status;
    @Schema(description = "Идентификаторы типов оборудования")
    private List<@Positive(message = "equipment ids can only be positive") Long> equipmentIds;
}
