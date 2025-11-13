package com.example.db;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DbApplication implements CommandLineRunner {

	public static void main(String[] args) {
        SpringApplication.run(DbApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("App Ready");
    }
}
