package com.example.examenmdefinitivo.persistence;

import com.example.examenmdefinitivo.entities.Mecanico;
import com.example.examenmdefinitivo.entities.Taller;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class TallerDao {
    @PersistenceContext
    private EntityManager entityManager;
    @Transactional
    public Mecanico crearMecanico(String nombre, boolean activo, Integer idTaller) {
        Mecanico m = new Mecanico();
        m.setNombre(nombre);
        m.setActivo(activo);

        Taller taller = entityManager.find(Taller.class, idTaller);
        m.setElTaller(taller);

        return m;
    }

    @Transactional
    public Mecanico actualizarMecanico(Mecanico m,String nombre, boolean activo){
        m.setNombre(nombre);
        m.setActivo(activo);
        entityManager.merge(m);

        return m;
    }

    @Transactional
    public void eliminarMecanico(Integer id) {
        Mecanico m = entityManager.find(Mecanico.class, id);

        entityManager.remove(m);
    }

}
