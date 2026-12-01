package ru.nabokovsg.referencebooks.dto.subElementBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные подэлемента элемента оборудования")
public class ResponseSubElementBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Наименование подэлемента")
    private String name;
    @Schema(description = "толщина стенки")
    private float wallThickness;
    @Schema(description = "Диаметр (габаритный размер)")
    private float diameter;
    @Schema(description = "Длина (габаритный размер)")
    private float length;
    @Schema(description = "Высота (габаритный размер)")
    private float height;
    @Schema(description = "Ширина (габаритный размер)")
    private float width;
}