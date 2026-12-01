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
@Table(name = "table_columns_book")
public class TableColumnBook {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "number")
    private Float number;
    @Column(name = "column_type")
    private String columnType;
    @Column(name = "column_name")
    private String columnName;
    @ManyToOne
    @JoinColumn(name = "sub_section_id")
    @JsonIgnore
    private DocumentSubsectionsBook subsection;
}