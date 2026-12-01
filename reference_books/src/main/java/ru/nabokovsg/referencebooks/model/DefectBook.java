package ru.nabokovsg.referencebooks.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.nabokovsg.referencebooks.enums.QualityAssessment;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "defects_book")
public class DefectBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "without_naming_parameter")
    private Boolean withoutNamingParameter;
    @Column(name = "quality_assessment")
    @Enumerated(EnumType.STRING)
    private QualityAssessment qualityAssessment;
    @Column(name = "min_diameter")
    private Float minDiameter;
    @Column(name = "max_diameter")
    private Float maxDiameter;
    @Column(name = "min_thickness")
    private Float minThickness;
    @Column(name = "max_thickness")
    private Float maxThickness;
    @Column(name = "total_length")
    private Float totalLength;
    @Column(name = "defects_quantity")
    private Integer defectsQuantity;
    @Column(name = "area_mm")
    private Float assessmentAreaMM;
    @Column(name = "area_percentage")
    private Float assessmentAreaPercentage;
    @Column(name = "length_mm")
    private Float totalLengthMM;
    @Column(name = "length_percentage")
    private Float totalLengthPercentage;
    @OneToMany(mappedBy = "defect",
            orphanRemoval = true,
            cascade = CascadeType.REMOVE,
            fetch = FetchType.EAGER)
    private List<MeasurementParameterBook> measuredParameters;
    @ManyToOne
    @JoinColumn(name = "documentation_id")
    @JsonIgnore
    private RegulatoryDocumentationBook documentation;
    @ManyToOne
    @JoinColumn(name = "equipment_id")
    @JsonIgnore
    private EquipmentBook equipment;
}