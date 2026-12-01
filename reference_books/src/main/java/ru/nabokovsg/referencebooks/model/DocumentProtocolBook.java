package ru.nabokovsg.referencebooks.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.nabokovsg.referencebooks.enums.MeasurementType;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "protocols_book")
public class DocumentProtocolBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "number")
    private Integer number;
    @Column(name = "name")
    private String name;
    @Column(name = "title")
    private String title;
    @Column(name = "measurement")
    @Enumerated(EnumType.STRING)
    private MeasurementType measurement;
    @ManyToOne
    @JoinColumn(name = "section_id")
    @JsonIgnore
    private DocumentSectionsBook section;
}