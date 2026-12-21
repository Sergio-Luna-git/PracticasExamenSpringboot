package com.example.examenrelaciones.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "protocolo")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"especialistas", "centro"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Protocolo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idProtocolo;

    @ManyToMany(mappedBy = "protocolos", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private Set<Especialista> especialistas = new HashSet<>();

    @ManyToOne(optional = false, cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    @JoinColumn(
            name = "centro_id",
            referencedColumnName = "idCentro",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_PROTOCOLO_CENTRO")
    )
    private Centro centro;
}
