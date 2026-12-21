package com.example.examenrlaciones1.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.Set;

@Data
@Entity
@Table(name="jugador")
public class Jugador {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String nick;

    @OneToOne(
            cascade = CascadeType.ALL,
            mappedBy = "elJugador"
    )
    private Perfil elPerfil;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(
            name = "losJugadores",
            foreignKey = @ForeignKey( name = "FK_JUGADORES_EQUIPO")
    )
    private Equipo losJugadores;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    @JoinTable(
            name = "torneojugadores",
            joinColumns = {
                    @JoinColumn(
                            name = "idJugador",
                            foreignKey = @ForeignKey(name = "FK_TORNEO_TORNEO")
                    )
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "idTorneo",
                            foreignKey = @ForeignKey( name = "FK_TORNEO_EQUIPO")
                    )
            }
    )
    private Set<Torneo> elTorneo;
}
