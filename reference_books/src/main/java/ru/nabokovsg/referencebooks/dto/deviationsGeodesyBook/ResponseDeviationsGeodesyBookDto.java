package ru.nabokovsg.referencebooks.dto.deviationsGeodesyBook;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные допустимых отклонений геодезических измерений")
public class ResponseDeviationsGeodesyBookDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Идентификатор типа оборудования")
    private Long equipmentId;
    @Schema(description = "Идентификатор нормативно-технического документа")
    private Long documentationId;
    @Schema(description = "Наличие теплоносителя")
    private Boolean withHeatCarrier;
    @Schema(description = "Состояние оборудования: true=новое,  false=старое")
    private Boolean condition;
    @Schema(description = "Максимальная допустимая осадка")
    private Integer acceptablePrecipitation;
    @Schema(description = "Максимальная допустимая разность для соседних точек)")
    private Integer maxDifferenceNeighboringPoints;
    @Schema(description = "Максимальная допустимая разность для диаметральных точек")
    private Integer maxDifferenceDiametricPoints;
}