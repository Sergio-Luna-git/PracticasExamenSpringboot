package com.frig0polla.practicaexamengemin1.services;


import com.frig0polla.practicaexamengemin1.entities.Socio;
import com.frig0polla.practicaexamengemin1.repositories.SocioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CrudSocio {
    private final SocioRepository socioRepository;

    public CrudSocio(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    //crear socio
    public Socio guardar(Socio socio) {
        return socioRepository.save(socio);
    }

    //leer todos los socios
    public List<Socio> leerSocios() {
        return socioRepository.findAll();
    }

    //leer socio por id
    public Optional<Socio> leerSocioId(Integer id){
        return socioRepository.findById(id);
    }

    //update socio
    public Socio newNombre(Integer id, String nuevoNombre) {
        Socio socio = socioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Socio no encontrado"));
        socio.setNombre(nuevoNombre);
        return socioRepository.save(socio);
    }

    //borrar socio
    public void eliminar(Integer id) {
        socioRepository.deleteById(id);
    }

}
