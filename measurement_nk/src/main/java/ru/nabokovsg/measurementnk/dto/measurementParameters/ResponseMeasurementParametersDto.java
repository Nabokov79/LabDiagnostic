package ru.nabokovsg.measurementnk.dto.measurementParameters;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные размеров дефекта(металла, св.соединения), ремонтов элементов оборудования")
public class ResponseMeasurementParametersDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Наименование измеренного параметра")
    private String name;
    @Schema(description = "Измеренное значение параметра")
    private Float measuredValue;
    @Schema(description = "Наименование единица измерения параметра")
    private String unitMeasurement;
}