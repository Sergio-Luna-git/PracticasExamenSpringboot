package com.example.examenrelaciones4.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Table( name = "profesor")
public class Profesor {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idProfesor;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "losProfesores"
    )
    private Set<Departamento> losDepartamentos = new HashSet<>();

    @OneToOne( cascade = CascadeType.ALL,
            mappedBy = "elRector")
    private Universidad laUniDelRector;

    @ManyToOne(
            cascade = CascadeType.ALL
    )
    @JoinColumn(
            name = "elDepaDeLosProfesores",
            foreignKey = @ForeignKey( name = "FK_ELDEPADELOSPROFESORES-DEPA")
    )
    private Departamento elDepaDeLosProfesores;

    @OneToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "elDirectorDelDepa"
    )
    private List<Departamento> losProfesoresDelDepaDelJedeDeDepa = new ArrayList<>();
}
