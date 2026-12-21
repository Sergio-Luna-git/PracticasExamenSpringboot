package com.example.examendefinitivo2.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@Transactional
public class Consultas {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Object[]> consulta1(String ciudad) {
        return entityManager
                .createQuery(
                        "select v.nombre, v.clinica.nombre " +
                                "from Veterinario v " +
                                "left join v.clinica c " +
                                "where c.ciudad = :ciudad " +
                                "and v.lasVacunas is empty ",
                        Object[].class
                ).setParameter("ciudad", ciudad)
                .getResultList();
    }

    public List<Object[]> consulta2 (LocalDate desde, LocalDate hasta){
        return entityManager
                .createQuery(
                        "select v.id, v.codigo " +
                                "from Vacuna v " +
                                "where v.fechaAplicacion <= :hasta " +
                                "and v.fechaAplicacion >= :desde " +
                                "order by v.fechaAplicacion asc, v.codigo",
                        Object[].class
                ).setParameter("desde", desde)
                .setParameter("hasta", hasta)
                .getResultList();
    }

    public List<Object[]> consulta3(Integer vacunaId) {
        return entityManager
                .createQuery(
                        "select count(v) " +
                                "from Veterinario v " +
                                "left join v.lasVacunas vv " +
                                "where vv.idVacuna = :vacunaId",
                        Object[].class
                ).setParameter("vacunaId", vacunaId)
                .getResultList();
    }

    public List<Object[]> consulta4(String fragmento) {
        return entityManager
                .createQuery(
                        "select distinct (c.nombre, c.ciudad, c.id) " +
                                "from Clinica c " +
                                "where lower(c.nombre) like lower(CONCAT('%', :fragmento, '%') ) " +
                                "and c.veterinarioDirector.activo = true ",
                        Object[].class
                ).setParameter("fragmento", fragmento)
                .getResultList();
    }
}
