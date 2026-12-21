package com.example.examenrlaciones1.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import java.util.Set;

@Data
@Entity
@Table( name = "equipo")
public class Equipo {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String nombre;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany(
            mappedBy = "losJugadores",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    private Set<Jugador> elEquipo;

}
