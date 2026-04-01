package br.com.alura.ScreenSound.repository;

import br.com.alura.ScreenSound.models.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
    Optional<Artist> findByNameContainingIgnoreCase(String artistName);

    boolean existsByNameContainingIgnoreCase(String artistName);
}
