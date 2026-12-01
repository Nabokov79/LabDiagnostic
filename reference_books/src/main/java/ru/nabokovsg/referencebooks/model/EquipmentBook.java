package ru.nabokovsg.referencebooks.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "equipments_book")
public class EquipmentBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "full_name")
    private String fullName;
    @Column(name = "short_name")
    private String shortName;
    @Column(name = "volume")
    private Integer volume;
    @Column(name = "model")
    private String model;
    @Column(name = "diameter")
    private float diameter;
    @Column(name = "length")
    private float length;
    @Column(name = "height")
    private float height;
    @Column(name = "width")
    private float width;
    @Column(name = "stabilization")
    private Integer periodStabilization;
    @Column(name = "diagnosis")
    private Integer periodDiagnosis;
    @OneToMany(mappedBy = "equipment",
            orphanRemoval = true,
            cascade = CascadeType.REMOVE,
            fetch = FetchType.LAZY)
    private Set<ElementBook> elements;
}