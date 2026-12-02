package ru.nabokovsg.measurementnk.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "defect_metals")
public class DefectMetal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "diagnostic_date")
    private LocalDate diagnosticDate;
    @Column(name = "equipmentUnit_id")
    private Long equipmentUnitId;
    @Column(name = "element_id")
    private Long elementId;
    @Column(name = "subelement_id")
    private Long subElementId;
    @Column(name = "name")
    private String name;
    @Column(name = "withoutNamingParameter")
    private Boolean withoutNamingParameter;
    @Column(name = "quality_assessment")
    private String qualityAssessment;
    @OneToMany(mappedBy = "branch",
            orphanRemoval = true,
            cascade = CascadeType.REMOVE,
            fetch = FetchType.LAZY)
    private Set<MeasurementParameters> measurementParameters;
    @Column(name = "archival")
    private Boolean archival;
}