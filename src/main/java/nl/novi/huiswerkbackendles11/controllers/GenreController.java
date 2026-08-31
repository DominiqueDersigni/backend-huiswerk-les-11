package nl.novi.huiswerkbackendles11.controllers;

import nl.novi.huiswerkbackendles11.entities.GenreEntity;
import nl.novi.huiswerkbackendles11.services.GenreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public List<GenreEntity> findAllGenres() {
        return genreService.findAllGenres();
    }

    @GetMapping("/{id}")
    public GenreEntity findGenreById(@PathVariable Long id) {
        return genreService.findGenreById(id);
    }

    @PostMapping
    public GenreEntity createGenre(@RequestBody GenreEntity genreEntity) {
        return genreService.createGenre(genreEntity);
    }

    @PutMapping("/{id}")
    public GenreEntity updateGenre(@PathVariable Long id, @RequestBody GenreEntity genreEntity) {
        return genreService.updateGenre(id, genreEntity);
    }

    @DeleteMapping("/{id}")
    public void deleteGenre(@PathVariable Long id) {
        genreService.deleteGenre(id);
    }
}