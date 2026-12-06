package ru.nabokovsg.laboratorynk.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.nabokovsg.laboratorynk.enums.ControlType;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employee_certificates")
public class EmployeeCertificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "control_type")
    @Enumerated(EnumType.STRING)
    private ControlType controlType;
    @Column(name = "qualification_level")
    private Integer qualificationLevel;
    @Column(name = "document_name")
    private String documentName;
    @Column(name = "document_number")
    private String documentNumber;
    @Column(name = "date_issue")
    private LocalDate dateIssueDocument;
    @Column(name = "expiration_date")
    private LocalDate expirationDateDocument;
    @Column(name = "certification_points")
    private String certificationPoints;
    @Column(name = "organization")
    private String organization;
    @Column(name = "employee_id")
    private Long employeeId;
}