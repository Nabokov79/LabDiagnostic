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
@Table(name = "ultrasonic_book")
public class UltrasonicInspectionBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "min_thickness")
    private Float minThickness;
    @Column(name = "max_thickness")
    private Float maxThickness;
    @Column(name = "equivalent_area")
    private Float equivalentArea;
    @Column(name = "height_notch")
    private Float heightNotch;
    @Column(name = "width_notch")
    private Float widthNotch;
    @ManyToOne
    @JoinColumn(name = "equipment_id")
    @JsonIgnore
    private EquipmentBook equipment;
    @ManyToOne
    @JoinColumn(name = "documentation_id")
    @JsonIgnore
    private RegulatoryDocumentationBook documentation;
}