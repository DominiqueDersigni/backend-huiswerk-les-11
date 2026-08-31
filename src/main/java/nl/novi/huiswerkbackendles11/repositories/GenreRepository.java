package nl.novi.huiswerkbackendles11.repositories;

import nl.novi.huiswerkbackendles11.entities.GenreEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<GenreEntity, Long> {
}
