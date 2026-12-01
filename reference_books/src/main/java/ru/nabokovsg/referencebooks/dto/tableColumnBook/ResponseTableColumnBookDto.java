package ru.nabokovsg.referencebooks.dto.tableColumnBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные шаблона раздела документа")
public class ResponseTableColumnBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Идентификатор подраздела документа")
    private Long subsectionId;
    @Schema(description = "Тип данных колонки")
    private String columnType;
    @Schema(description = "Наименование колонки")
    private String columnName;
}