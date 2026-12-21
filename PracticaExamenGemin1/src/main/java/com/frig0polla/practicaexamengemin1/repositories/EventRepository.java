package com.frig0polla.practicaexamengemin1.repositories;


import com.frig0polla.practicaexamengemin1.entities.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Evento, Integer> {
}
