package ru.nabokovsg.measurementnk.dto.defectWelded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.measurementnk.dto.measurementParameters.ResponseMeasurementParametersDto;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные о дефекте сварного соединения")
public class ResponseDefectWeldedDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Дата диагностиагностики")
    private LocalDate diagnosticDate;
    @Schema(description = "Идентификатор единицы оборудования")
    private Long equipmentUnitId;
    @Schema(description = "Идентификатор первого элемента типа оборудования")
    private Long firstElementId;
    @Schema(description = "Идентификатор первого подэлемента элемента оборудования")
    private Long firstSubElementId;
    @Schema(description = "Идентификатор второго элемента типа оборудования")
    private Long secondElementId;
    @Schema(description = "Идентификатор второго подэлемента элемента оборудования")
    private Long secondSubElementId;
    @Schema(description = "Наименование дефекта")
    private String name;
    @Schema(description = "Номер сварного соединения")
    private Integer weldJointNumber;
    @Schema(description = "Оценка качества")
    private String qualityAssessment;
    @Schema(description = "Измеренные размеры дефекта")
    private List<ResponseMeasurementParametersDto> measurementParameters;
    @Schema(description = "Архивная запись")
    private Boolean archival;
}