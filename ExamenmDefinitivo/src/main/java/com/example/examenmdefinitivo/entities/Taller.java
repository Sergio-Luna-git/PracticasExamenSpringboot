package com.example.examenmdefinitivo.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table( name = "taller")
public class Taller {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idTaller;

    @Column
    private String nombre;

    @Column
    private String ciudad;

    @OneToOne( cascade = CascadeType.ALL,
    mappedBy = "tallerDelJefe")
    private Mecanico jefeTaller;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany( cascade = CascadeType.PERSIST,
    fetch = FetchType.LAZY,
    mappedBy = "elTaller")
    private List<Mecanico> losMecanicos = new ArrayList<>();


}
