package com.example.examendefinitivo2;

import com.example.examendefinitivo2.repositories.Consultas;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class ExamenDefinitivo2Application implements CommandLineRunner {

    private final Consultas consulta;

    public ExamenDefinitivo2Application(Consultas consultas) {
        this.consulta = consultas;
    }

    public void run( String ...args) {

        mostrar("Consulta 1:", consulta.consulta1("Valencia"));
        LocalDate desde = LocalDate.of(2020,12,31);
        LocalDate hasta = LocalDate.now();
        mostrar("Consulta 2:", consulta.consulta2(desde, hasta));
        mostrar("Consulta 3: ", consulta.consulta3(2));
        mostrar("Consulta 4:", consulta.consulta4("a"));

    }



    public void mostrar(String consulta, List<Object[]> resultado){
        System.out.println(consulta);
        resultado.forEach(fila -> System.out.println(Arrays.toString(fila)));
    }
    public static void main(String[] args) {
        SpringApplication.run(ExamenDefinitivo2Application.class, args);
    }

}
