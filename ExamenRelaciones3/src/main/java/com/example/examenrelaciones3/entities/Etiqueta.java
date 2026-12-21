package com.example.examenrelaciones3.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table( name = "etiqueta")
public class Etiqueta {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idEtiqueta;

    @Column
    private String nombre;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.ALL
    )
    @JoinTable(
            name = "etiquetasDesarrollador",
            joinColumns = {
                     @JoinColumn(
                             name = "idEtiqueta",
                             foreignKey = @ForeignKey( name = "FK_ETIQUETAS_ETIQUETA")
                     )
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "idDesarrollador",
                            foreignKey = @ForeignKey( name = "FK_ETIQUETAS_DESARROLADOR")
                    )
            }
    )
    private Set<Desarrollador> losDesarrolladores = new HashSet<>();
}
