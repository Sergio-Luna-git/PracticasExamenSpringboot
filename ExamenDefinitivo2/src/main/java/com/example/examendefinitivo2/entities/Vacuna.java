package com.example.examendefinitivo2.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table( name = "vacuna")
public class Vacuna {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Integer idVacuna;

    @Column
    private String codigo;

    @Column
    private LocalDate fechaAplicacion;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany( cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "VeterinariosVacunas",
            joinColumns = {
                    @JoinColumn (
                            name = "idVacuna",
                            foreignKey = @ForeignKey( name = "FK_VACUNASVETERINARIOS")
                    )
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "idVeterinario",
                            foreignKey = @ForeignKey( name = "FK_VETERINARIOSVACUNAS")
                    )
            }
    )
    private Set<Veterinario> losVeterinarios = new HashSet<>();


}
