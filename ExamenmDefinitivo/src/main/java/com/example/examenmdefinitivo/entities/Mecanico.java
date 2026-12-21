package com.example.examenmdefinitivo.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;
@Data
@Entity
@Table( name = "mecanico")
public class Mecanico {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idMecanico;

    @Column
    private String nombre;

    @Column
    private Boolean activo;

    @OneToOne( cascade = CascadeType.ALL)
    @JoinColumn(
            name = "tallerDelJefe",
            referencedColumnName = "idTaller",
            foreignKey = @ForeignKey( name = "FK_TALLER_JEFE")
    )
    private Taller tallerDelJefe;

    @ManyToOne( cascade = CascadeType.ALL)
    @JoinColumn(
            name = "elTaller",
            foreignKey = @ForeignKey( name = "FK_TELLERYMECANICOS")
    )
    private Taller elTaller;

    @ManyToMany( cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "losMecanicos")
    private Set<Revision> lasRevisiones = new HashSet<>();
}
