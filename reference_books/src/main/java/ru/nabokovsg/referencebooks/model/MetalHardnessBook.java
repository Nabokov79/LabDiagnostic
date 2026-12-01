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
@Table(name = "metal_hardness_book")
public class MetalHardnessBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "diameter")
    private Float diameter;
    @Column(name = "thickness")
    private Float thickness;
    @Column(name = "min_hardness")
    private Integer minAcceptableHardness;
    @Column(name = "max_hardness")
    private Integer maxAcceptableHardness;
    @Column(name = "measurement_error")
    private Float measurementError;
    @ManyToOne
    @JoinColumn(name = "documentation_id")
    @JsonIgnore
    private RegulatoryDocumentationBook documentation;
    @OneToOne
    @JoinColumn(name = "element_id")
    @JsonIgnore
    private ElementBook element;
    @OneToOne
    @JoinColumn(name = "part_element_id")
    @JsonIgnore
    private SubElementBook partElement;
}