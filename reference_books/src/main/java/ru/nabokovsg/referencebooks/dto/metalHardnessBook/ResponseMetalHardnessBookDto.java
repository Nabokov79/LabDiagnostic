package ru.nabokovsg.referencebooks.dto.metalHardnessBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные допустимых толщин элементов оборудования")
public class ResponseMetalHardnessBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Минимальный допустимый диаметр")
    private Float diameter;
    @Schema(description = "Минимальная допустимая толщина стенки")
    private Float thickness;
    @Schema(description = "Минимальная допустимая твердость металла элемента")
    private Integer minAcceptableHardness;
    @Schema(description = "Максимальная допустимая твердость металла элемента")
    private Integer maxAcceptableHardness;
    @Schema(description = "Допустимая погрешность измерения")
    private Float measurementError;
}