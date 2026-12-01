package ru.nabokovsg.enterprisestructure.dto.heatSupplySource;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные источника теплоснабжения")
public class ResponseHeatSupplySourceDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Наименование источника")
    private String name;
    @Schema(description = "Aдрес")
    private String address;
}