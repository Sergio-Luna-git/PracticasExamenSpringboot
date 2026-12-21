package com.example.examenrelaciones.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class Consultas {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Object[]> consulta1(){
        return entityManager
                .createQuery(
                        "select c.nombre, c."
                )
    }
}
