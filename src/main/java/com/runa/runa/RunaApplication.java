package com.runa.runa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.sql.DataSource;
import java.sql.Connection;

@SpringBootApplication
public class RunaApplication {

    public static void main(String[] args) {
        SpringApplication.run(RunaApplication.class, args);
    }

    @Bean
    CommandLineRunner testConnection(DataSource dataSource) {
        return args -> {
            try (Connection conn = dataSource.getConnection()) {
                String dbProduct = conn.getMetaData().getDatabaseProductName();
                System.out.println("Conexion exitosa a BD: " + dbProduct);
            } catch (Exception e) {
                System.out.println("ERROR conectando a la BD");
                e.printStackTrace();
            }
        };
    }
}
