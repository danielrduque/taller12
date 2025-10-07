package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;

@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class, HibernateJpaAutoConfiguration.class })
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);

        // Ejecutar todos los ejemplos desde la clase Examples.
        // Se lanza en un hilo separado para no bloquear el hilo principal del arranque
        // de Spring Boot.
        Thread examplesRunner = new Thread(() -> {
            try {
                Examples.main(args);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Ejecución de ejemplos interrumpida");
            }
        }, "ExamplesRunner");
        examplesRunner.setDaemon(false);
        examplesRunner.start();

    }

}
