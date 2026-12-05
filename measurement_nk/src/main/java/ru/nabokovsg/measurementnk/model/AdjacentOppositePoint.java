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
@Table(name = "adjacent_opposite_points")
public class AdjacentOppositePoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "point_type")
    @Enumerated(EnumType.STRING)
    private TypeGeodeticPoint pointType;
    @Column(name = "diagnostic_date")
    private LocalDate diagnosticDate;
    @Column(name = "equipment_id")
    private Long equipmentUnitId;
    @Column(name = "first_point")
    private Integer firstPoint;
    @Column(name = "second_point")
    private Integer secondPoint;
    @Column(name = "precipitation")
    private Integer precipitation;
    @Column(name = "quality_assessment")
    private String qualityAssessment;
    @Column(name = "archival")
    private Boolean archival;
}