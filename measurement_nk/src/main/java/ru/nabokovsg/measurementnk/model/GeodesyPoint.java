package ru.nabokovsg.measurementnk.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.nabokovsg.measurementnk.enums.TypeGeodeticPoint;

import java.time.LocalDate;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "geodesy_points")
public class GeodesyPoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "diagnostic_date")
    private LocalDate diagnosticDate;
    @Column(name = "point_type")
    @Enumerated(EnumType.STRING)
    private TypeGeodeticPoint pointType;
    @Column(name = "equipment_id")
    private Long equipmentUnitId;
    @Column(name = "place_measurement")
    private Integer placeMeasurement;
    @Column(name = "point")
    private Integer point;
    @Column(name = "place_measurement")
    private Integer deviation;
    @Column(name = "precipitation")
    private Integer precipitation;
    @Column(name = "quality_assessment")
    private String qualityAssessment;
}