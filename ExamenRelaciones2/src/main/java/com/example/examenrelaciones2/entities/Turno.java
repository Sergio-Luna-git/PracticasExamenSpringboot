package com.example.examenrelaciones2.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Set;

@Data
@Entity
@Table( name = "turno")
public class Turno {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idTurno;

    @Column
    private Integer codigo;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    @JoinTable(
            name = "TurnoMedicos",
            joinColumns = {
                    @JoinColumn(
                            name = "idTurno",
                            foreignKey = @ForeignKey( name = "FK_TURNOEMPL_TURNO"))
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "idMedico",
                            foreignKey = @ForeignKey(name = "FK_TURNOEMPL_MEDICO")
                    )
            }
    )
    private Set<Medico> losMedicos;

}
