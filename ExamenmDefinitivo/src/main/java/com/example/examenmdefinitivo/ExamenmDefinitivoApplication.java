package com.example.examenmdefinitivo;

import com.example.examenmdefinitivo.repositories.Consultas;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class ExamenmDefinitivoApplication implements CommandLineRunner {

    LocalDate desde = LocalDate.of(2022, 1, 1);
    LocalDate hasta = LocalDate.of(2026,12,31);

    private final Consultas consultas;

    public ExamenmDefinitivoApplication(Consultas consultas) {
        this.consultas = consultas;
    }
    public void run(String ...args) {
        mostrar("Consulta 1: ", consultas.consulta1("ejemplo"));
        mostrar("Consulta 2: ", consultas.consulta2(desde, hasta));
        mostrar("Consulta 3: ", consultas.consulta3(2));
        mostrar("Consulta 4: ", consultas.consulta4("fer"));

    }

    public static void main(String[] args) {
        SpringApplication.run(ExamenmDefinitivoApplication.class, args);
    }

    void mostrar(String texto, List<Object[]> consulta){
        System.out.println(texto);
        consulta.forEach(fila -> System.out.println(Arrays.toString(fila)));
    }

}
