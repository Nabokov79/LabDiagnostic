package ru.nabokovsg.laboratorynk.dto.employeeCertificate;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@Schema(description = "Данные для изменения информации об аттестации сотрудника лаборатории")
public class UpdateLaboratoryCertificateDto {

    @Schema(description = "Идентификатор")
    @NotNull(message = "id should not be null")
    @Positive(message = "id can only be positive")
    private Long id;
    @Schema(description = "Вид контроля")
    @NotNull(message = "controlType should not be null")
    @NotBlank(message = "controlType should not be blank")
    private String controlType;
    @Schema(description = "Квалификационный уровень")
    @NotNull(message = "qualificationLevel should not be null")
    @Positive(message = "qualificationLevel can only be positive")
    private Integer qualificationLevel;
    @Schema(description = "Наименования документа об аттестации")
    @NotNull(message = "documentName should not be null")
    @NotBlank(message = "documentName should not be blank")
    private String documentName;
    @Schema(description = "Номер документа об аттестации")
    @NotNull(message = "documentNumber should not be null")
    @NotBlank(message = "documentNumber should not be blank")
    private String documentNumber;
    @Schema(description = "Дата выдачи документа")
    @NotNull(message = "documentName should not be null")
    private LocalDate dateIssueDocument;
    @Schema(description = "Дата окончания действия документа")
    @NotNull(message = "expirationDateDocument should not be null")
    private LocalDate expirationDateDocument;
    @Schema(description = "Пункты аттестации")
    @NotNull(message = "certificationPoints should not be null")
    @NotBlank(message = "certificationPoints should not be blank")
    private String certificationPoints;
    @Schema(description = "Аттестационная организация")
    @NotNull(message = "organization should not be null")
    @NotBlank(message = "organization should not be blank")
    private String organization;
    @Schema(description = "Идентификатор сотрудника")
    @NotNull(message = "employeeId should not be null")
    @Positive(message = "employeeId can only be positive")
    private Long employeeId;
}