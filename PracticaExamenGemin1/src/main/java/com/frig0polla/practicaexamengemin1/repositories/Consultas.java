
package com.frig0polla.practicaexamengemin1.repositories;

import com.frig0polla.practicaexamengemin1.entities.Club;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
@Transactional
public class Consultas {
    @PersistenceContext
    private EntityManager entityManager;

    //Consulta 1: Filtrar y retornar todos los
    // socios con estado activo = true que pertenezcan
    // a una ciudad específica.

    public List<Object[]> consulta1(String ciudad) {
        return entityManager
                .createQuery(
                        "select s.nombre, s.activo, s.elClub " +
                                "from Socio s " +
                                "left join s.elClub c " +
                                "where c.ciudad = :ciudad " +
                                "and s.activo = true ",
                        Object[].class
                ).setParameter("ciudad", ciudad)
                .getResultList();
    }

    //Consulta 2: Obtener el listado de eventos programados
    // a partir de una fecha concreta, ordenados cronológicamente
    // de forma ascendente.

    public List<Object[]> consulta2(LocalDate fecha) {
        return entityManager
                .createQuery(
                        "select e.titulo " +
                                "from Evento e " +
                                "where e.fecha >= :fecha " +
                                "order by e.fecha asc ",
                        Object[].class
                ).setParameter("fecha", fecha)
                .getResultList();
    }

    //Consulta 3: Contar o listar los socios registrados
    // o inscritos en un evento particular utilizando su
    // identificador (eventoId).

    public List<Object[]> consulta3(Integer id) {
        return entityManager
                .createQuery(
                        "select e.titulo, count(s) " +
                                "from Evento e " +
                                "left join e.losSocios s " +
                                "where e.id = :id " +
                                "group by e.titulo, e.id ",
                        Object[].class
                ).setParameter("id", id)
                .getResultList();
    }


    //Consulta 4: Buscar clubes cuyo nombre contenga un
    // texto parcial (insensible a mayúsculas/minúsculas)
    // y que dispongan de al menos un socio activo.

    public List<Object[]> consulta4(String texto) {
        return entityManager
                .createQuery(
                        "select distinct c " +
                                "from Club c " +
                                "left join c.losSocios s " +
                                "where lower(c.nombre) like lower(concat('%', :texto, '%')) " +
                                "and s.activo = true ",
                        Object[].class
                ).setParameter("texto", texto)
                .getResultList();
    }
}
