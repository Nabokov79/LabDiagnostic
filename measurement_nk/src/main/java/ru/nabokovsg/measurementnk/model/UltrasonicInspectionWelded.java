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
@Table(name = "ultrasonic_inspection_welds")
public class UltrasonicInspectionWelded {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "diagnostic_date")
    private LocalDate diagnosticDate;
    @Column(name = "equipment_id")
    private Long equipmentUnitId;
    @Column(name = "first_element_id")
    private Long firstElementId;
    @Column(name = "first_sub_element_id")
    private Long firstSubElementId;
    @Column(name = "second_element_id")
    private Long secondElementId;
    @Column(name = "second_sub_element_id")
    private Long secondSubElementId;
    @Column(name = "no_defect")
    private Boolean noDefectRecorded;
    @Column(name = "start_coordinate_hours")
    private Integer startCoordinateHours;
    @Column(name = "start_coordinate_mm")
    private Integer startCoordinateMinutes;
    @Column(name = "end_coordinate_hours")
    private Integer endCoordinateHours;
    @Column(name = "end_coordinate_mm")
    private Integer endCoordinateMinutes;
    @Column(name = "three_dimensional")
    private Boolean threeDimensional;
    @Column(name = "flat")
    private Boolean flat;
    @Column(name = "oblique")
    private Boolean oblique;
    @Column(name = "transverse")
    private Boolean transverse;
    @Column(name = "defect_description")
    private String defectDescription;
    @Column(name = "extent_defect")
    private Float extentDefect;
    @Column(name = "standard_size")
    private String standardSize;
    @Column(name = "weld_joint_number")
    private Integer weldJointNumber;
    @Column(name = "quality_assessment")
    private String qualityAssessment;
    @Column(name = "archival")
    private Boolean archival;
}