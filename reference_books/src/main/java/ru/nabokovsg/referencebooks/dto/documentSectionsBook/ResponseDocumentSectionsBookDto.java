package ru.nabokovsg.referencebooks.dto.documentSectionsBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные шаблона раздела документа")
public class ResponseDocumentSectionsBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Идентификатор шаблона документа")
    private Long documentId;
    @Schema(description = "Номер раздела")
    private Integer number;
    @Schema(description = "Наименование раздела")
    private String name;
}