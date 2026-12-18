package com.frig0polla.practicaexamengemin1.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table( name = "socio")
public class Socio {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private String nombre;

    @Column
    private Boolean activo;

    @OneToOne( cascade = CascadeType.ALL )
    @JoinColumn(
            name = "club",
            referencedColumnName = "presidente",
            unique = true,
            foreignKey = @ForeignKey( name = "FK_SOCIO_CLUB"))
    private Club club;

    @ManyToOne( cascade = CascadeType.PERSIST)
    @JoinColumn(
            name = "elClub",
            foreignKey = @ForeignKey( name = "FK_SOCIOS_CLUB"))
    private Club elClub;

}
