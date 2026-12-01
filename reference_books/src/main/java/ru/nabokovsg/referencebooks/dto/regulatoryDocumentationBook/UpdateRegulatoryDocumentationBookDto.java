package ru.nabokovsg.referencebooks.dto.regulatoryDocumentationBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения информации нормативно-технической документации")
public class UpdateRegulatoryDocumentationBookDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Тип документа")
    @NotNull(message = "type should not be null")
    @NotBlank(message = "type should not be blank")
    private String type;
    @Schema(description = "Номер документа")
    @NotNull(message = "number should not be null")
    @NotBlank(message = "number should not be blank")
    @Max(value = 120, message = "number can't be more than 120")
    private String number;
    @Schema(description = "Наименование документа")
    @NotNull(message = "name should not be null")
    @NotBlank(message = "name should not be blank")
    @Max(value = 120, message = "name can't be more than 120")
    private String name;
    @Schema(description = "Область распространения документа")
    @NotBlank(message = "areaDistribution should not be blank")
    private String areaDistribution;
    @Schema(description = "Статус документа")
    @NotNull(message = "status should not be null")
    @NotBlank(message = "status should not be blank")
    private String status;
    @Schema(description = "Идентификаторы типов оборудования")
    private List<@Positive(message = "equipment ids can only be positive") Long> equipmentIds;
}