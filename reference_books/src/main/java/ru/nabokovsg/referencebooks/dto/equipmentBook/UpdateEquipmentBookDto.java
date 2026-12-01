package ru.nabokovsg.referencebooks.dto.equipmentBook;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения информации о виде оборудования")
public class UpdateEquipmentBookDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Полное наименование")
    @NotNull(message = "fullName should not be null")
    @NotBlank(message = "fullName should not be blank")
    @Max(value = 120, message = "fullName can't be more than 120")
    private String fullName;
    @Schema(description = "Краткое наименование")
    @NotNull(message = "shortName should not be null")
    @NotBlank(message = "shortName should not be blank")
    @Max(value = 120, message = "shortName can't be more than 120")
    private String shortName;
    @Schema(description = "Объем оборудования типа ёмкость")
    @Positive(message = "volume can only be positive")
    private Integer volume;
    @Schema(description = "Модель")
    @NotBlank(message = "model should not be blank")
    @Max(value = 120, message = "model can't be more than 120")
    private String model;
    @Schema(description = "Диаметр")
    @Positive(message = "diameter can only be positive")
    private float diameter;
    @Schema(description = "Длина")
    @Positive(message = "length can only be positive")
    private float length;
    @Schema(description = "Высота")
    @Positive(message = "height can only be positive")
    private float height;
    @Schema(description = "Ширина")
    @Positive(message = "width can only be positive")
    private float width;
    @Schema(description = "Период стабилизации основания")
    @Positive(message = "periodStabilization can only be positive")
    private Integer periodStabilization;
    @Schema(description = "Период диагностики")
    @Positive(message = "periodDiagnosis can only be positive")
    private Integer periodDiagnosis;
}