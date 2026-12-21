package com.example.examenrelaciones3.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table( name = "proyecto")
public class Proyecto {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idProyecto;

    @Column
    private String nombre;

    @OneToMany( cascade = CascadeType.ALL,
    fetch = FetchType.LAZY,
    mappedBy = "elProyecto")
    private List<Desarrollador> lsoDesarrolladoresProyecto = new ArrayList<>();

    @OneToOne(
            cascade = CascadeType.ALL,
            mappedBy = "elJefeProyecto"
    )
    private Desarrollador elProyectoConJefe;
}
