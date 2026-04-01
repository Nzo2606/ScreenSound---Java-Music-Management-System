package br.com.alura.ScreenSound;

import br.com.alura.ScreenSound.main.Main;
import br.com.alura.ScreenSound.repository.ArtistRepository;
import br.com.alura.ScreenSound.repository.MusicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenSoundApplication implements CommandLineRunner {

	@Autowired
	private ArtistRepository artistRepository;

	@Autowired
	private MusicRepository musicRepository;

	public static void main(String[] args) {
		SpringApplication.run(ScreenSoundApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Main main = new Main(artistRepository, musicRepository);
		main.displaysMenu();
	}
	}
