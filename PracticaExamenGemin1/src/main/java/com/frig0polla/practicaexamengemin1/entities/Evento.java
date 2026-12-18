package com.frig0polla.practicaexamengemin1.entities;


import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table( name = "evento")
public class Evento {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String titulo;

    @Column
    private LocalDate fecha;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "losEventos"
    )
    private Set<Socio> losSocios = new HashSet<>();

}
