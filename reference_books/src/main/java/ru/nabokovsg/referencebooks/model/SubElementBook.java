package ru.nabokovsg.referencebooks.model;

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
@Table(name = "sub_elements_book")
public class SubElementBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "diameter")
    private float diameter;
    @Column(name = "wall_thickness")
    private float wallThickness;
    @Column(name = "length")
    private float length;
    @Column(name = "height")
    private float height;
    @Column(name = "width")
    private float width;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "element_id")
    private ElementBook element;
}