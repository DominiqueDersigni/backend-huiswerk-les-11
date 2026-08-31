package nl.novi.huiswerkbackendles11.services;

import nl.novi.huiswerkbackendles11.entities.GenreEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Deze GenreService is een tijdelijke oplossing om een echte GenreService na te bootsen.
 * In de volgende les zul je deze GenreService moeten aanpassen of een nieuwe GenreService maken,
 * zodat het gebruik maakt van een database in plaats van een ArrayList.
 * De beschikbare methodes in deze Service zijn:
 * - findAllGenres
 * - findGenreById
 * - createGenre
 * - updateGenre
 * - deleteGenre
 */
@Service
public class GenreService {


    private final ArrayList<GenreEntity> genreEntityRepository;

    public GenreService() {
        genreEntityRepository = new ArrayList<>();
    }

    /**
     * Haalt alle record uit de mock-database op.
     * Als de mock-database leeg is, wordt een lege lijst gertourneerd.
     * @return
     */
    public List<GenreEntity> findAllGenres() {
        return genreEntityRepository;
    }

    /**
     * Haalt een bestaande Genre-record op uit de mock-database op basis van het id.
     * Als er geen record bestaat met dat id, wordt een Exception opgegooid.
     * @param id
     * @return
     */
    public GenreEntity findGenreById(Long id) {
        return genreEntityRepository.stream().filter(g -> g.getId().equals(id)).findFirst().orElseThrow(()->new IndexOutOfBoundsException("Genre met ID " + id + " niet gevonden"));
    }

    /**
     * Slaat een nieuw Genre-record op in de mock-database en maakt daarbij een uniek ID aan voor het object.
     * @param genreEntity Het te creëren en op te slaan genre. Moet niet `null` zijn.
     * @return Het opgeslagen Genre-object met het toegekende id.
     */
    public GenreEntity createGenre(GenreEntity genreEntity) {
        genreEntity.setId(findNextId(genreEntityRepository));
        genreEntityRepository.add(genreEntity);
        return genreEntity;

    }

    /**
     * Update een bestaande Genre-record uit de mock-database op basis van het id.
     * @param id
     * @param genreEntityInput
     * @return
     */
    public GenreEntity updateGenre(Long id, GenreEntity genreEntityInput){
        GenreEntity existingGenreEntityEntity = findGenreById(id);

        existingGenreEntityEntity.setName(genreEntityInput.getName());
        existingGenreEntityEntity.setDescription(genreEntityInput.getDescription());
    }

    /**
     * Verwijderd een Genre uit de mock-database op basis van het id
     * @param id
     */
    public void deleteGenre(Long id) {
        try{
            GenreEntity existingGenreEntityEntity = findGenreById(id);
            genreEntityRepository.remove(existingGenreEntityEntity);
        } catch (IndexOutOfBoundsException _) {
        }

    }

    /**
     * Een database maakt automatisch de volgende, unieke Primary Key voor je.
     * Deze helper-methode bootst die functionaliteit na in de ArrayList.
     */
    private Long findNextId(ArrayList<GenreEntity> genreEntityRepository) {
        Long highest = 0L;
        if(!genreEntityRepository.isEmpty()){
            for(GenreEntity genreEntity : genreEntityRepository){
                if(genreEntity.getId() > highest){
                    highest = genreEntity.getId();
                }
            }
        }
        return highest+1;
    }

}