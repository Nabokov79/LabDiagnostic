package ru.nabokovsg.referencebooks.dto.documentSubSectionsBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные шаблона раздела документа")
public class ResponseDocumentSubSectionsBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Идентификатор шаблона документа")
    private Long documentId;
    @Schema(description = "Идентификатор раздела документа")
    private Long sectionId;
    @Schema(description = "Номер подраздела")
    private Integer number;
    @Schema(description = "Наименование раздела")
    private String name;
    @Schema(description = "Произвольный текст пользователя")
    private String userText;
    @Schema(description = "Текст выводимый перед таблицей, при ее наличии")
    private String textBeforeTable;
    @Schema(description = "Текст выводимый после таблицы, при ее наличии")
    private String textAfterTable;
    @Schema(description = "Тип данных подраздела")
    private String date;
}