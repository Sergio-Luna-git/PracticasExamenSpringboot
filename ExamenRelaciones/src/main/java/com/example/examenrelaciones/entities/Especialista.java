package com.example.examenrelaciones.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "especialista")
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"centroDirector", "centroAsignado", "centroAuditoria", "protocolos"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Especialista {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idEspecialista;

    @OneToOne(optional = false, fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(
            name = "centro_director_id",
            referencedColumnName = "idCentro",
            nullable = false,
            unique = true,
            foreignKey = @ForeignKey(name = "FK_ESPECIALISTA_CENTRO_DIRECTOR")
    )
    private Centro centroDirector;

    @ManyToOne(optional = false, fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(
            name = "centro_asignado_id",
            referencedColumnName = "idCentro",
            nullable = false,
            foreignKey = @ForeignKey(name = "FK_ESPECIALISTA_CENTRO_ASIGNADO")
    )
    private Centro centroAsignado;

    @ManyToOne(optional = true, fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(
            name = "centro_auditoria_id",
            referencedColumnName = "idCentro",
            foreignKey = @ForeignKey(name = "FK_ESPECIALISTA_CENTRO_AUDITORIA")
    )
    private Centro centroAuditoria;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
            name = "especialista_protocolo",
            joinColumns = @JoinColumn(
                    name = "especialista_id",
                    referencedColumnName = "idEspecialista",
                    foreignKey = @ForeignKey(name = "FK_ESPECIALISTA_PROTOCOLO_ESPECIALISTA")
            ),
            inverseJoinColumns = @JoinColumn(
                    name = "protocolo_id",
                    referencedColumnName = "idProtocolo",
                    foreignKey = @ForeignKey(name = "FK_ESPECIALISTA_PROTOCOLO_PROTOCOLO")
            )
    )
    private Set<Protocolo> protocolos = new HashSet<>();
}
