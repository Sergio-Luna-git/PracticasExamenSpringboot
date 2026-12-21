package com.example.examenmdefinitivo.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table( name = "revision")
public class Revision {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idRevision;

    @Column
    private String codigo;

    @Column
    private LocalDate fecha;

    @ManyToMany( cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "mecanicosRevisiones",
            joinColumns = {
                    @JoinColumn(
                            name = "idRevisiones",
                            foreignKey = @ForeignKey( name = "FK_REVISIONESMECANICOS")
                    )
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "idMecanicos",
                            foreignKey = @ForeignKey( name = "FK_MECANICOSREVISIONES")
                    )
            }

    )
    private Set<Mecanico> losMecanicos = new HashSet<>();
}
