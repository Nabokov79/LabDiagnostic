package ru.nabokovsg.measurementnk.dto.measurementParameters;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения размеров дефекта(металла, св.соединения), ремонтов элементов оборудования")
public class UpdateMeasurementParametersDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Тип измеренного параметра")
    @NotNull(message = "parameterType should not be null")
    @NotBlank(message = "parameterType should not be blank")
    private String parameterType;
    @Schema(description = "Измеренное значение параметра")
    @NotNull(message = "measuredValue should not be null")
    @Positive(message = "measuredValue can only be positive")
    private Float measuredValue;
    @Schema(description = "Единица измерения параметра")
    @NotNull(message = "unitMeasurement should not be null")
    @NotBlank(message = "unitMeasurement should not be blank")
    private String unitMeasurement;
}