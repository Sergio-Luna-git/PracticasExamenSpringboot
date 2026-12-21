package com.example.examendefinitivo2.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table( name = "veterinario" )
public class Veterinario {
    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY )
    private Integer idVeterinario;

    @Column
    private String nombre;

    @Column
    private Boolean activo;

    @OneToOne(
            cascade = CascadeType.ALL,
            mappedBy = "veterinarioDirector"
    )
    private Clinica clinica;

    @ManyToOne( cascade = CascadeType.ALL,
    fetch = FetchType.LAZY)
    @JoinColumn(
            name = "laClinica",
            foreignKey = @ForeignKey( name = "FK_CLINICAEMPLEADOS")
    )
    private Clinica laClinica;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany( cascade = CascadeType.PERSIST,
                 fetch = FetchType.LAZY,
    mappedBy = "losVeterinarios")
    private Set<Vacuna> lasVacunas = new HashSet<>();

}
