package com.frig0polla.practicaexamengemin1.entities;

import jakarta.persistence.*;
import lombok.Data;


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

    @Column
    private String namePresidente;

    @OneToMany

}
