package com.frig0polla.practicaexamengemin1.services;


import com.frig0polla.practicaexamengemin1.entities.Evento;
import com.frig0polla.practicaexamengemin1.repositories.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CrudEvento {
    private final EventRepository eventoRepository;

    public CrudEvento(EventRepository eventRepository) {
        this.eventoRepository = eventRepository;
    }

    //Crear evento
    public Evento crearEvento(Evento evento) {
        return eventoRepository.save(evento);
    }


    //buscar eventos totales
    public List<Evento> leerTodosEventos() {
        return eventoRepository.findAll();
    }

    //buscar eventos por ID
    public Optional<Evento> buscarEventoID (Integer id) {
        return eventoRepository.findById(id);
    }

    //modificar titulo evento
    public Evento modificarEvento( Integer id, String titulo ) {
        Evento evento = eventoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el evento"));
        evento.setTitulo(titulo);
        return eventoRepository.save(evento);

    }

    // eliminar eveto por id
    public void eliminarEvento(Integer id) {
        eventoRepository.deleteById(id);
    }
}
