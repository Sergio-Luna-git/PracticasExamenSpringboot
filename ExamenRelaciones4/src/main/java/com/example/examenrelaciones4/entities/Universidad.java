package com.example.examenrelaciones4.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table( name = "universidad")
public class Universidad {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Integer idUniversidad;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(
            name = "elRector",
            referencedColumnName = "idProfesor",
            unique = true,
            foreignKey = @ForeignKey( name = "FK_UNIVERSIDAD_RECTOR")
    )
    private Profesor elRector;

    @OneToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "losDepartametnosDeLaUni"
    )
    private List<Departamento> laUniversidaYSusDepartamentos = new ArrayList<>();





}
