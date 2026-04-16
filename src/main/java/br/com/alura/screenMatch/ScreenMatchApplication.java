package br.com.alura.screenMatch;

import br.com.alura.screenMatch.service.ConsumirAPI;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenMatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConsumirAPI api = new ConsumirAPI();
		var json =  api.obterDados("https://www.omdbapi.com/?t=gilmore+girls&Season=1&apikey=90aa8218");
		System.out.println(json);
	}
}
