package ru.nabokovsg.measurementnk.model;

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
@Table(name = "visual_inspections")
public class VisualInspection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "diagnostic_date")
    private LocalDate diagnosticDate;
    @Column(name = "equipment_id")
    private Long equipmentUnitId;
    @Column(name = "result_description")
    private String resultDescription;
    @Column(name = "quality_assessment")
    private String qualityAssessment;
    @Column(name = "archival")
    private Boolean archival;
}