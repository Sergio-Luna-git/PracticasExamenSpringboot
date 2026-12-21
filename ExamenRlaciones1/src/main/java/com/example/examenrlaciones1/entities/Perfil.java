package com.example.examenrlaciones1.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table( name = "perfil")
public class Perfil {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String bio;


    @JoinColumn(
            name = "elJugador",
            referencedColumnName = "id",
            unique = true,
            foreignKey = @ForeignKey( name = "FK_JUGADOR_PERFIL")
    )
    @OneToOne(cascade = CascadeType.PERSIST)
    private Jugador elJugador;

}
