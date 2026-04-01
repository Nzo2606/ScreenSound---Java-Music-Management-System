package br.com.alura.ScreenSound.utils;

import br.com.alura.ScreenSound.models.Artist;

import java.util.Scanner;

public class Utils {

    private final Scanner reader = new Scanner(System.in);

   public Artist createArtist(String name, String type){
        Artist artist = new Artist();
        artist.setName(name);
        artist.setType(type);
        return artist;
    }
    public Artist handleCreateArtistPrompt(String artistName, String option){
       Artist artist = new Artist();
        while (true){
            if (option.equals("Y")){
                System.out.print("Provide the artist type (solo, duo, band): ");
                var artistType = reader.nextLine().toLowerCase().trim();
                artist = createArtist(artistName, artistType);
                break;
            } else if (option.equals("N")) {
                break;

            } else {
                System.out.println("Please enter a valid option!");
            }
        }
        return artist;
    }



}
