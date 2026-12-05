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
@Table(name = "geodesic_measurements")
public class GeodesicMeasurement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "diagnostic_date")
    private LocalDate diagnosticDate;
    @Column(name = "equipment_id")
    private Long equipmentUnitId;
    @Column(name = "with_heat_carrier")
    private Boolean withHeatCarrier;
    @Column(name = "condition")
    private Boolean condition;
    @Column(name = "place_measurement")
    private Integer placeMeasurement;
    @Column(name = "reference_point")
    private Integer referencePoint;
    @Column(name = "control_point")
    private Integer controlPoint;
    @Column(name = "transition")
    private Integer transition;
}