package br.com.alura.ScreenSound.main;

import br.com.alura.ScreenSound.models.Artist;
import br.com.alura.ScreenSound.models.Music;
import br.com.alura.ScreenSound.repository.ArtistRepository;
import br.com.alura.ScreenSound.repository.MusicRepository;
import br.com.alura.ScreenSound.utils.Utils;

import java.util.*;

public class Main {

    private final Scanner reader = new Scanner(System.in);

    private final ArtistRepository artistRepository;

    private final MusicRepository musicRepository;

    private final Utils utils = new Utils();

    public Main(ArtistRepository artistRepository, MusicRepository musicRepository) {
        this.artistRepository = artistRepository;
        this.musicRepository = musicRepository;
    }

    public void displaysMenu(){
        var option = -1;

        while(option != 0){
            var menu = """
                    *** Screen Sound Music ***
                    
                    1 - Register artists
                    2 - Register musics
                    3 - List artists
                    4 - List musics
                    5 - Search musics by artists

                    0 - Leave
                    """;
            System.out.println(menu);
            System.out.print("Option: ");
            option = reader.nextInt();
            reader.nextLine();

            switch (option){
                case 1:
                    registerArtists();
                    break;
                case 2:
                    registerMusics();
                    break;
                case 3:
                    listArtists();
                    break;
                case 4:
                    listMusics();
                    break;
                case 5:
                    searchMusicsByArtists();
                    break;
                case 0:
                    System.out.println("Leaving...");
                    break;
            }
        }
    }
    private void registerArtists() {
            System.out.print("\nProvide the artist name: ");
            var artistName = reader.nextLine();
            if (artistRepository.existsByNameContainingIgnoreCase(artistName)){
                System.out.println("The given artist already exist in the database!");

                return;
            }
            System.out.print("Provide the artist type (solo, duo, band): ");
            var artistType = reader.nextLine().toLowerCase().trim();
            var artist = utils.createArtist(artistName, artistType);
            artistRepository.save(artist);

    }


    private void registerMusics() {
        Music music = new Music();
        System.out.println("Provide the music name: ");
        var musicName = reader.nextLine();
        music.setName(musicName);
        System.out.println("Provide the artist name: ");
        var artistName = reader.nextLine();

        Optional<Artist> existantArtist = artistRepository.findByNameContainingIgnoreCase(artistName);
        if (existantArtist.isPresent()){
            music.setArtist(existantArtist.get());
            musicRepository.save(music);
        }else {
            System.out.print("Provide the artist type (solo, duo, band): ");
            var artistType = reader.nextLine().toLowerCase().trim();

            var artist = utils.createArtist(artistName, artistType);
            artistRepository.save(artist);
            music.setArtist(artist);
            musicRepository.save(music);
        }

    }
    private void listMusics() {
        List <Music> musicList = musicRepository.findAll();
        musicList.stream()
                .sorted(Comparator.comparing(music -> music.getArtist().getName()))
                .forEach(m -> System.out.println(m.getName() + " - " + m.getArtist().getName()));
    }

    private void listArtists() {
        List <Artist> artistList = artistRepository.findAll();
        artistList.stream()
                .sorted(Comparator.comparing(Artist::getName))
                .forEach(a -> System.out.println(" - " + a.getName() + " | " + a.getType()));
    }

    private void searchMusicsByArtists() {
        System.out.print("Enter an artist to search his musics: ");
        var artistName = reader.nextLine();
        Optional<Artist> existingArtist = artistRepository.findByNameContainingIgnoreCase(artistName);
        if (existingArtist.isPresent()){
            List<Music> musicsFromArtist = musicRepository.musicsByArtists(artistName);
            System.out.println(" \nMusics from " + existingArtist.get().getName() + ": \n");
            musicsFromArtist.forEach(m -> System.out.println(" - " + m.getName()));
        }else{
            System.out.println("There aren't any artist with this name!");
            
            System.out.println("Would you like to create this artist instead? (Y/N): ");
            var option = reader.nextLine().toUpperCase().trim();
            var artist = utils.handleCreateArtistPrompt(artistName, option);
            artistRepository.save(artist);
            }

        }

    }

