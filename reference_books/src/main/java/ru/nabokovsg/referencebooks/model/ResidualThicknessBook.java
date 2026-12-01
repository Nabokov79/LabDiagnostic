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
@Table(name = "thicknesses_book")
public class ResidualThicknessBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "diameter")
    private Float diameter;
    @Column(name = "thickness")
    private Float thickness;
    @Column(name = "acceptable_thickness_mm")
    private Float  minAcceptableThicknessMM;
    @Column(name = "acceptable_thickness_percent")
    private Float minAcceptableThicknessPercent;
    @Column(name = "acceptable_thinning_mm")
    private Float  maxAcceptableThinningMM;
    @Column(name = "acceptable_thinning_percent")
    private Float maxAcceptableThinningPercent;
    @Column(name = "measurement_error")
    private Float measurementError;
    @ManyToOne
    @JoinColumn(name = "documentation_id")
    @JsonIgnore
    private RegulatoryDocumentationBook documentation;
    @ManyToOne
    @JoinColumn(name = "element_id")
    @JsonIgnore
    private ElementBook element;
    @ManyToOne
    @JoinColumn(name = "sub_element_id")
    @JsonIgnore
    private SubElementBook subElement;
}