package com.example.examendefinitivo2.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table( name = "clinica")
public class Clinica {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Integer idClinica;

    @Column
    private String nombre;

    @Column
    private String ciudad;

    @OneToOne( cascade = CascadeType.ALL )
    @JoinColumn(
            name = "veterinarioDirector",
            referencedColumnName = "idVeterinario",
            foreignKey = @ForeignKey( name = "FK_CLINICAVETERINARIO")
    )
    private Veterinario veterinarioDirector;

    @OneToMany( cascade = CascadeType.ALL,
    mappedBy = "laClinica")
        private List<Veterinario> losVeterinarios;
}
