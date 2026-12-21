package com.example.examenrelaciones2.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table( name = "hospital")
public class Hospital {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idHospital;

    @Column
    private String nombre;

    @OneToOne
    @JoinColumn(
            name = "director",
            referencedColumnName = "idMedico",
            unique = true,
            foreignKey = @ForeignKey( name = "FK_HOS_DIRECT")
    )
    private Medico hospitalDirigido;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "elHospital"
    )
    private List<Medico> losMedicos = new ArrayList<>();

}
