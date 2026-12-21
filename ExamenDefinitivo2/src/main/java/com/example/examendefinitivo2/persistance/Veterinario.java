package com.example.examendefinitivo2.persistance;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class Veterinario {
    @PersistenceContext
    private EntityManager entityManager;

    public Veterinario crearVeterinario(String nombre, Boolean activo, Integer clinicaId) {
        Veterinario v = new Veterinario();
        v.
    }
}
