package ru.nabokovsg.referencebooks.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.nabokovsg.referencebooks.enums.SubsectionsData;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "subsections_book")
public class DocumentSubsectionsBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "number")
    private Integer number;
    @Column(name = "name")
    private String name;
    @Column(name = "user_text")
    private String userText;
    @Column(name = "text_before_table")
    private String textBeforeTable;
    @Column(name = "text_after_table")
    private String textAfterTable;
    @Column(name = "measurement")
    @Enumerated(EnumType.STRING)
    private SubsectionsData date;
    @ManyToOne
    @JoinColumn(name = "section_id")
    @JsonIgnore
    private DocumentSectionsBook section;
    @ManyToOne
    @JoinColumn(name = "document_id")
    @JsonIgnore
    private DiagnosticsDocumentsBook document;
}