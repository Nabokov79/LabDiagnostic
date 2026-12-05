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
@Table(name = "residual_thicknesses")
public class ResidualThickness {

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
    @Column(name = "min_thickness")
    private Float minThickness;
    @Column(name = "max_thickness")
    private Float maxThickness;
    @Column(name = "thickness")
    private Float residualThickness;
    @Column(name = "thinning")
    private Float thinning;
    @Column(name = "measurement_error")
    private Float measurementError;
    @Column(name = "archival")
    private Boolean archival;
}