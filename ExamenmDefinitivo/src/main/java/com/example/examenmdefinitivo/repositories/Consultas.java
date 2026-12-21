package com.example.examenmdefinitivo.repositories;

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
                        "select m.id, m.nombre, m.activo, t.ciudad " +
                                "from Mecanico m " +
                                "left join m.elTaller t " +
                                "where m.activo = true " +
                                "and m.lasRevisiones is empty " +
                                "and t.ciudad = :ciudad ",
                        Object[].class
                ).setParameter("ciudad", ciudad)
                .getResultList();
    }

    public List<Object[]> consulta2(LocalDate desde, LocalDate hasta) {
        return entityManager
                .createQuery(
                        "select r.idRevision, r.codigo, r.fecha " +
                                "from Revision r " +
                                "where r.fecha >= :desde and r.fecha <= :hasta " +
                                "order by r.fecha asc, r.codigo ",
                        Object[].class
                ).setParameter("desde", desde)
                .setParameter("hasta", hasta)
                .getResultList();
    }

    public List<Object[]> consulta3(Integer idRevision) {
        return entityManager
                .createQuery(
                        "select count(m) " +
                                "from Revision r " +
                                "left join r.losMecanicos m " +
                                "where r.idRevision = :idRevision",
                        Object[].class
                ).setParameter("idRevision", idRevision)
                .getResultList();
    }

    public List<Object[]> consulta4(String fragmentoNombre) {
        return entityManager
                .createQuery(
                        "select distinct t.idTaller, t.nombre, t.ciudad " +
                                "from Taller t " +
                                "left join t.losMecanicos m " +
                                "where t.jefeTaller.activo = true " +
                                "and lower(t.nombre) like lower(concat('%', :fragmentoNombre, '%')) " +
                                "and m.activo = true ",
                        Object[].class
                ). setParameter("fragmentoNombre", fragmentoNombre)
                .getResultList();

    }
}

