package ru.nabokovsg.referencebooks.dto.documentSubSectionsBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.referencebooks.dto.tableColumnBook.NewTableColumnBookDto;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для добавления нового шаблона подраздела документа")
public class NewDocumentSubSectionsBookDto {

    @Schema(description = "Идентификатор шаблона документа")
    private Long documentId;
    @Schema(description = "Идентификатор раздела документа")
    private Long sectionId;
    @Schema(description = "Номер подраздела")
    @NotNull(message = "number should not be null")
    @Positive(message = "number can only be positive")
    private Integer number;
    @Schema(description = "Наименование раздела")
    @NotNull(message = "section name should not be null")
    @NotBlank(message = "section name should not be blank")
    @Max(value = 120, message = "section name can't be more than 120")
    private String name;
    @Schema(description = "Произвольный текст пользователя")
    @NotBlank(message = "userText should not be blank")
    @Max(value = 120, message = "userText can't be more than 120")
    private String userText;
    @Schema(description = "Текст выводимый перед таблицей, при ее наличии")
    @NotBlank(message = "textBeforeTable should not be blank")
    @Max(value = 120, message = "textBeforeTable can't be more than 120")
    private String textBeforeTable;
    @Schema(description = "Текст выводимый после таблицы, при ее наличии")
    @NotBlank(message = "textAfterTable should not be blank")
    @Max(value = 120, message = "textAfterTable can't be more than 120")
    private String textAfterTable;
    @Schema(description = "Тип данных подраздела")
    private String date;
    @Schema(description = "Текст выводимый после таблицы, при ее наличии")
    private List<NewTableColumnBookDto> columns;
}