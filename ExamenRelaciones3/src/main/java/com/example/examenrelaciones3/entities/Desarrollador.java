package com.example.examenrelaciones3.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table( name = "desarrollador")
public class Desarrollador {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idDesarrollador;

    @Column
    private String nick;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(cascade = CascadeType.ALL,
    fetch = FetchType.LAZY,
    mappedBy = "losDesarrolladores")
    private Set<Etiqueta> lasEtiquetas = new HashSet<>();

    @ManyToOne( cascade = CascadeType.PERSIST)
    private Proyecto elProyecto;

    @OneToOne
    @JoinColumn(
            name = "elJefeProyecto",
            referencedColumnName = "idProyecto",
            unique = true,
            foreignKey = @ForeignKey( name = "FK_PROYECTO_JEFEPROYECTO")
    )
    private Proyecto elJefeProyecto;
}
