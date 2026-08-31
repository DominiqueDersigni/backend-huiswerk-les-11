package nl.novi.huiswerkbackendles11.services;

import nl.novi.huiswerkbackendles11.entities.GenreEntity;
import nl.novi.huiswerkbackendles11.repositories.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<GenreEntity> findAllGenres() {
        return genreRepository.findAll();
    }

    private GenreEntity getGenreById(Long id) {
        Optional<GenreEntity> result = genreRepository.findById(id);
        if (result.isPresent()) {
            return result.get();
        } else {
            return null;
        }
    }

    public GenreEntity findGenreById(Long id) {
        return getGenreById(id);
    }

    public GenreEntity createGenre(GenreEntity genreEntity) {
        return genreRepository.save(genreEntity);
    }

    public GenreEntity updateGenre(Long id, GenreEntity genreEntityInput) {
        GenreEntity existingGenre = getGenreById(id);
        if (existingGenre == null) {
            return null;
        }
        existingGenre.setName(genreEntityInput.getName());
        existingGenre.setDescription(genreEntityInput.getDescription());
        return genreRepository.save(existingGenre);
    }

    public void deleteGenre(Long id) {
        if (genreRepository.existsById(id)) {
            genreRepository.deleteById(id);
        }
    }
}