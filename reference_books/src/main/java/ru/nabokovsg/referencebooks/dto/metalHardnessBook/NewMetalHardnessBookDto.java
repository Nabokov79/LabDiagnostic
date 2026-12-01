package ru.nabokovsg.referencebooks.dto.metalHardnessBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Данные для добавления допустимой твердости металла")
public class NewMetalHardnessBookDto {

    @Schema(description = "Идентификатор нормативно-технического документа")
    @NotNull(message = "documentation id should not be null")
    @Positive(message = "documentation id can only be positive")
    private Long documentationId;
    @Schema(description = "Идентификатор элемента оборудования")
    @NotNull(message = "element id should not be null")
    @Positive(message = "element id can only be positive")
    private Long elementId;
    @Schema(description = "Идентификатор подэлемента элемента оборудования")
    @Positive(message = "partElement id can only be positive")
    private Long subElementId;
    @Schema(description = "Минимальный допустимый диаметр")
    @Positive(message = "diameter can only be positive")
    private Float diameter;
    @Schema(description = "Минимальная допустимая толщина стенки")
    @Positive(message = "thickness can only be positive")
    private Float thickness;
    @Schema(description = "Минимальная допустимая твердость металла элемента")
    @NotNull(message = "minAcceptableHardness should not be null")
    @Positive(message = "minAcceptableHardness can only be positive")
    private Integer minAcceptableHardness;
    @Schema(description = "Максимальная допустимая твердость металла элемента")
    @Positive(message = "maxAcceptableHardness can only be positive")
    private Integer maxAcceptableHardness;
    @Schema(description = "Допустимая погрешность измерения")
    @NotNull(message = "measurementError should not be null")
    @Positive(message = "measurementError can only be positive")
    private Float measurementError;
}