package ru.nabokovsg.referencebooks.model;

import jakarta.persistence.*;
import lombok.*;
import ru.nabokovsg.referencebooks.enums.RegulatoryDocumentationStatus;

import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "regulatory_documentations_book")
public class RegulatoryDocumentationBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "type")
    private String type;
    @Column(name = "number")
    private String number;
    @Column(name = "name")
    private String name;
    @Column(name = "area_distribution")
    private String areaDistribution;
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private RegulatoryDocumentationStatus status;
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "documentations_equipments",
            joinColumns =  {@JoinColumn(name = "document_id")},
            inverseJoinColumns = {@JoinColumn(name = "equipment_id")})
    @ToString.Exclude
    private Set<EquipmentBook> equipments;
}