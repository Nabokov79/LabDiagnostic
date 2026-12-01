package ru.nabokovsg.enterprisestructure.dto.organization;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import ru.nabokovsg.enterprisestructure.dto.branch.ResponseBranchDto;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные организации")
public class ResponseOrganizationDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Полное наименование")
    private String fullName;
    @Schema(description = "Краткое наименование")
    private String shortName;
    @Schema(description = "Филиалы")
    private List<ResponseBranchDto> branches;
}