package br.com.allyson.fipeProj;

import br.com.allyson.fipeProj.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FipeProjApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(FipeProjApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.showMenu();
	}
}
