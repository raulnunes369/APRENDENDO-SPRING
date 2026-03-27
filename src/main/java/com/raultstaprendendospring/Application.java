package com.raultstaprendendospring;

import com.raultstaprendendospring.infrastructure.entity.Usuario;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);

		Usuario joao = new Usuario("Joao da Silva", "joaodasilva@gmail.com", "12345");
		System.out.println(joao.getEmail());
	}
}
