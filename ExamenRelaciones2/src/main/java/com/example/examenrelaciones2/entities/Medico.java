package com.example.examenrelaciones2.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Table( name = "medico")
public class Medico {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idMedico;

    @Column
    private String nombre;

    @OneToOne(
            cascade = CascadeType.ALL,
            mappedBy = "hospitalDirigido"
    )
    private Hospital directorHospital;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany( cascade = CascadeType.PERSIST,
                 fetch = FetchType.LAZY,
                 mappedBy = "losMedicos")
    private Set<Turno> losTurnos = new HashSet<>();

    @ManyToOne(
            cascade = CascadeType.PERSIST
    )
    @JoinColumn(
            name = "losMedicosDelHospital",
            foreignKey = @ForeignKey( name = "FK_MEDICOS_HOSPTIAL")
    )
    private Hospital elHospital;


}
