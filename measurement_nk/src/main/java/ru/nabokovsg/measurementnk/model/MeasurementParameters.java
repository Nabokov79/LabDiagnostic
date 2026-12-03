package ru.nabokovsg.measurementnk.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "measurement_parameters")
public class MeasurementParameters {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "unit_measurement")
    private String unitMeasurement;
    @Column(name = "calculate_thickness")
    private Boolean calculateByResidualThickness;
    @Column(name = "acceptable_min_value_mm")
    private Float acceptableMinValueMM;
    @Column(name = "acceptable_min_value_percentage")
    private Float acceptableMinValuePercentage;
    @Column(name = "acceptable_max_value_mm")
    private Float acceptableMaxValueMM;
    @Column(name = "acceptable_max_value_percentage")
    private Float acceptableMaxValuePercentage;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "defect_metal_id")
    @JsonIgnore
    private DefectMetal defectMetal;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "defect_welded_id")
    @JsonIgnore
    private DefectWelded defectWelded;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "repair_metal_id")
    @JsonIgnore
    private RepairMetal repairMetal;
}