package ru.nabokovsg.referencebooks.dto.elementBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "Данные для добавления элемента оборудования")
public class NewElementBookDto {

    @Schema(description = "Идентификатор типа оборудования")
    @NotNull(message = "equipment id should not be null")
    @Positive(message = "equipment id can only be positive")
    private Long equipmentId;
    @Schema(description = "Наименование элемента")
    @NotNull(message = "element name should not be null")
    @NotBlank(message = "element name should not be blank")
    @Max(value = 120, message = "name can't be more than 120")
    private String name;
    @Schema(description = "толщина стенки")
    @Positive(message = "wallThickness can only be positive")
    private float wallThickness;
    @Schema(description = "Диаметр (габаритный размер)")
    @Positive(message = "diameter can only be positive")
    private float diameter;
    @Schema(description = "Длина (габаритный размер)")
    @Positive(message = "length can only be positive")
    private float length;
    @Schema(description = "Высота (габаритный размер)")
    @Positive(message = "height can only be positive")
    private float height;
    @Schema(description = "Ширина (габаритный размер)")
    @Positive(message = "width can only be positive")
    private float width;
}