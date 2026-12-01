package ru.nabokovsg.referencebooks.dto.documentSectionsBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные шаблоне раздела документа")
public class UpdateDocumentSectionsBookDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Номер раздела")
    @NotNull(message = "number should not be null")
    @Positive(message = "number can only be positive")
    private Integer number;
    @Schema(description = "Наименование раздела")
    @NotNull(message = "section name should not be null")
    @NotBlank(message = "section name should not be blank")
    @Max(value = 120, message = "section name can't be more than 120")
    private String name;
}