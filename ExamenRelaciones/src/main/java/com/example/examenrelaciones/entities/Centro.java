package com.example.examenrelaciones.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "centro")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"director", "plantilla", "auditorias", "centroProtocolos"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Centro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idCentro;

    @OneToOne(
            mappedBy = "centroDirector",
            optional = false
    )
    private Especialista director;

    @OneToMany(
            mappedBy = "centroAsignado",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    private List<Especialista> plantilla = new ArrayList<>();

    @OneToMany(
            mappedBy = "centroAuditoria",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    private List<Especialista> auditorias = new ArrayList<>();

    @OneToMany(
            mappedBy = "centro",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY
    )
    private List<Protocolo> centroProtocolos = new ArrayList<>();
}
