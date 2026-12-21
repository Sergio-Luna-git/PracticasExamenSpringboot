package com.frig0polla.practicaexamengemin1;

import com.frig0polla.practicaexamengemin1.entities.Evento;
import com.frig0polla.practicaexamengemin1.entities.Socio;
import com.frig0polla.practicaexamengemin1.repositories.Consultas;
import com.frig0polla.practicaexamengemin1.services.CrudEvento;
import com.frig0polla.practicaexamengemin1.services.CrudSocio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;


@SpringBootApplication
public class PracticaExamenGemin1Application implements CommandLineRunner {


    private final CrudSocio crudSocio;
    private final Consultas consultas;
    private final CrudEvento crudEvento;

    public PracticaExamenGemin1Application(CrudSocio crudSocio, Consultas consultas, CrudEvento crudEvento) {
        this.crudSocio = crudSocio;
        this.consultas = consultas;
        this.crudEvento = crudEvento;
    }

    @Override
    public void run(String... args) {
        System.out.println("Creción evento: ");
        Evento evento = new Evento();
        evento.setTitulo("Evento nuevo");
        crudEvento.crearEvento(evento);
        System.out.println("Creación socio: ");
        Socio socio = new Socio();
        socio.setNombre("Socio nuevo");
        crudSocio.guardar(socio);

        System.out.println("Mosterar todos los socios: ");
        crudSocio.leerSocios()
                .forEach(socioLeido -> System.out.println(socioLeido));
        System.out.println("Mostrar todos los eventos: ");
        crudEvento.leerTodosEventos()
                .forEach(eventoLeido -> System.out.println(eventoLeido));

        System.out.println("Mostrar socio por id: ");
        crudSocio.leerSocioId(4);
        System.out.println("Mostrar evento por id: ");
        crudEvento.buscarEventoID(4);

        System.out.println("Modificar socio: ");
        crudSocio.newNombre(4, "Nuevo nombre");
        System.out.println("Modificar evento: ");
        crudEvento.modificarEvento(4, "Nombre cambiado");

        mostrar("Consulta 1: ",consultas.consulta1("Ejemplo"));
        mostrar("Consulta 2: ",consultas.consulta2(LocalDate.now()));
        mostrar("Consulta 3: ",consultas.consulta3(4));
        mostrar("Consulta 4: ",consultas.consulta4("Ejemplo"));

        System.out.println("Eliminar socio: ");
        crudSocio.eliminar(4);
        System.out.println("Eliminar evento: ");
        crudEvento.eliminarEvento(4);
    }
        private void mostrar (String texto, List<Object[]> resultado_consultas) {
            System.out.println(texto);
            resultado_consultas.forEach(fila -> System.out.println(Arrays.toString(fila)));
        }


    public static void main(String[] args) {
        SpringApplication.run(PracticaExamenGemin1Application.class, args);
    }

}
