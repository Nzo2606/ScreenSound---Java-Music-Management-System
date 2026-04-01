package br.com.alura.ScreenSound.repository;

import br.com.alura.ScreenSound.models.Music;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MusicRepository extends JpaRepository<Music, Long> {

    @Query("SELECT m FROM Music m WHERE m.artist.name ILIKE %:artistName%")
    List<Music> musicsByArtists(String artistName);
}
