package com.frig0polla.practicaexamengemin1.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;


@Data
@Entity
@Table( name = "club" )
public class Club {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String nombre;

    @Column
    private String ciudad;

    @Column
    private Integer copas;

    @Column ( unique = true )
    private String namePresidente;

    @OneToMany(
            mappedBy = "elClub",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @EqualsAndHashCode.Exclude
    @ToString.Exclude
    private List<Socio> losSocios = new ArrayList<>();

}
