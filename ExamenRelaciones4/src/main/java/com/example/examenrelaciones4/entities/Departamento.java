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
@Table( name = "departamento")
public class Departamento {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idDepartamento;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany( cascade = CascadeType.ALL)
    @JoinTable(
            name = "departamentoProfesores",
            joinColumns = {
                    @JoinColumn(
                            name = "idDepartamento",
                            foreignKey = @ForeignKey( name = "FK_DEPARTAMENTOSESTUDIANTILES_DEPARTAMENTO")
                    )
            },
            inverseJoinColumns = {
                     @JoinColumn(
                             name = "idProfesores",
                             foreignKey = @ForeignKey( name = "FK_DEPARTAMENTOSESTUDIANTILES_PROFESOR")
                     )
            }
    )
    private Set<Profesor> losProfesores = new HashSet<>();

    @ManyToOne(
            cascade = CascadeType.ALL
    )
    @JoinColumn(
            name = "losDepartametnosDeLaUni",
            foreignKey = @ForeignKey( name = "FK_LOSDEPADELAUNI-UNI")
    )
    private Universidad losDepartametnosDeLaUni;

    @OneToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "elDepaDeLosProfesores"
    )
    private List<Profesor> losProfesoresDelDepa = new ArrayList<>();

    @ManyToOne(cascade = CascadeType.ALL)
    private Profesor elDirectorDelDepa;


}
