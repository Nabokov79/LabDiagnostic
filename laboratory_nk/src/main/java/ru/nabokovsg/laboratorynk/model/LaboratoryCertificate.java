package ru.nabokovsg.laboratorynk.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "laboratory_certificates")
public class LaboratoryCertificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "department_id")
    private Long departmentId;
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
}