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
@Table(name = "defect_welds")
public class DefectWelded {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "diagnostic_date")
    private LocalDate diagnosticDate;
    @Column(name = "equipment_id")
    private Long equipmentUnitId;
    @Column(name = "element_id")
    private Long elementId;
    @Column(name = "sub_element_id")
    private Long subElementId;
    @Column(name = "name")
    private String name;
    @Column(name = "standard_size")
    private String standardSize;
    @Column(name = "weld_joint_number")
    private Integer weldJointNumber;
    @Column(name = "without_naming_parameter")
    private Boolean withoutNamingParameter;
    @Column(name = "quality_assessment")
    private String qualityAssessment;
    @OneToMany(mappedBy = "defectWelded",
            orphanRemoval = true,
            cascade = CascadeType.REMOVE,
            fetch = FetchType.LAZY)
    private Set<MeasurementParameters> measurementParameters;
    @Column(name = "archival")
    private Boolean archival;
}