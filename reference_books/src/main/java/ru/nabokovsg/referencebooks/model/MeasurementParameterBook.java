package ru.nabokovsg.referencebooks.model;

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
@Table(name = "measurement_parameters_book")
public class MeasurementParameterBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "unit_measurement")
    private String unitMeasurement;
    @Column(name = "acceptable_min_mm")
    private Float acceptableMinValueMM;
    @Column(name = "acceptable_min_percentage")
    private Float acceptableMinValuePercentage;
    @Column(name = "acceptable_max_mm")
    private Float acceptableMaxValueMM;
    @Column(name = "acceptable_max_percentage")
    private Float acceptableMaxValuePercentage;
    @Column(name = "calculate_residual_thickness")
    private Boolean calculateByResidualThickness;
    @ManyToOne
    @JoinColumn(name = "defect_id")
    @JsonIgnore
    private DefectBook defect;
    @ManyToOne
    @JoinColumn(name = "repair_id")
    @JsonIgnore
    private RepairBook repair;
}