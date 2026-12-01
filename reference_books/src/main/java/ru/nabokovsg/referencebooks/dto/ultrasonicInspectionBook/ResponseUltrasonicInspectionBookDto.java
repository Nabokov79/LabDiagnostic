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
@Schema(description = "Значение допустимого дефекта металла при ультразвуковом контроле")
public class ResponseUltrasonicInspectionBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Минимальная толщина стенки")
    private Float minThickness;
    @Schema(description = "Максимальная толщина стенки")
    private Float maxThickness;
    @Schema(description = "Эквивалентная площадь дефекта")
    private Float equivalentArea;
    @Schema(description = "Высота зарубки")
    private Float heightNotch;
    @Schema(description = "Ширина зарубки")
    private Float widthNotch;
}