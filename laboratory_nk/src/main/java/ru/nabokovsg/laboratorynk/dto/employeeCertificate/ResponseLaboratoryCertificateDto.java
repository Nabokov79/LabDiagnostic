package ru.nabokovsg.laboratorynk.dto.employeeCertificate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные информации об аттестации сотрудника лаборатории")
public class ResponseLaboratoryCertificateDto {

    @Schema(description = "Идентификатор")
    private Long id;
    @Schema(description = "Вид контроля")
    private String controlType;
    @Schema(description = "Квалификационный уровень")
    private Integer qualificationLevel;
    @Schema(description = "Наименования документа об аттестации")
    private String documentName;
    @Schema(description = "Номер документа об аттестации")
    private String documentNumber;
    @Schema(description = "Дата выдачи документа")
    private LocalDate dateIssueDocument;
    @Schema(description = "Дата окончания действия документа")
    private LocalDate expirationDateDocument;
    @Schema(description = "Пункты аттестации")
    private String certificationPoints;
    @Schema(description = "Аттестационная организация")
    private String organization;
    @Schema(description = "Идентификатор сотрудника")
    private Long employeeId;
}