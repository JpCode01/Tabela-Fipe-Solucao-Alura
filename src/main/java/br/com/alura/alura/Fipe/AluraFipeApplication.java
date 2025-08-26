package br.com.alura.alura.Fipe;

import br.com.alura.alura.Fipe.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AluraFipeApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(AluraFipeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.exibeMenu();
	}
}
