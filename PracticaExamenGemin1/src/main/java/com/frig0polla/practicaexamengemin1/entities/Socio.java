package com.frig0polla.practicaexamengemin1.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.lang.classfile.FieldElement;
import java.util.HashSet;
import java.util.Set;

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
            referencedColumnName = "namePresidente",
            unique = true,
            foreignKey = @ForeignKey( name = "FK_SOCIO_CLUB"))
    private Club club;

    @ManyToOne( cascade = CascadeType.PERSIST )
    @JoinColumn(
            name = "elClub",
            foreignKey = @ForeignKey( name = "FK_SOCIOS_CLUB"))
    private Club elClub;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @JoinTable(
            name = "SocioEvento",
            joinColumns = {
                    @JoinColumn(
                            name = "idSocio",
                            foreignKey = @ForeignKey( name = "FK_SOCIO_ID"))
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "idEvento",
                            foreignKey = @ForeignKey(name = "FK_EVENTO_ID"))
            }
    )
    private Set<Evento> losEventos = new HashSet<>();

}
