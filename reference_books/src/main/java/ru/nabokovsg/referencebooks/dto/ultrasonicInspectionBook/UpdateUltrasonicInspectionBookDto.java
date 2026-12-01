package ru.nabokovsg.referencebooks.dto.ultrasonicInspectionBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения значения допустимого дефекта металла при ультразвуковом контроле")
public class UpdateUltrasonicInspectionBookDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Идентификатор типа оборудования")
    @NotNull(message = "equipment id should not be null")
    @Positive(message = "equipment id can only be positive")
    private Long equipmentId;
    @Schema(description = "Идентификатор нормативно-технического документа")
    @NotNull(message = "documentation id should not be null")
    @Positive(message = "documentation id can only be positive")
    private Long documentationId;
    @Schema(description = "Минимальная толщина стенки")
    @NotNull(message = "minThickness should not be null")
    @Positive(message = "minThickness can only be positive")
    private Float minThickness;
    @Schema(description = "Максимальная толщина стенки")
    @Positive(message = "maxThickness can only be positive")
    private Float maxThickness;
    @Schema(description = "Эквивалентная площадь дефекта")
    @Positive(message = "equivalentAre can only be positive")
    private Float equivalentArea;
    @Schema(description = "Высота зарубки")
    @Positive(message = "heightNotch can only be positive")
    private Float heightNotch;
    @Schema(description = "Ширина зарубки")
    @Positive(message = "widthNotch can only be positive")
    private Float widthNotch;
}