package ru.nabokovsg.referencebooks.dto.equipmentBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные вида оборудования")
public class ResponseEquipmentBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Полное наименование")
    private String fullName;
    @Schema(description = "Краткое наименование")
    private String shortName;
    @Schema(description = "Объем оборудования типа ёмкость")
    private Integer volume;
    @Schema(description = "Модель")
    private String model;
    @Schema(description = "Диаметр")
    private float diameter;
    @Schema(description = "Длина")
    private float length;
    @Schema(description = "Высота")
    private float height;
    @Schema(description = "Ширина")
    private float width;
    @Schema(description = "Период стабилизации основания")
    private Integer periodStabilization;
    @Schema(description = "Период диагностики")
    private Integer periodDiagnosis;
}