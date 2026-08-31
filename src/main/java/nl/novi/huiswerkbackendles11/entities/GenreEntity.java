package nl.novi.huiswerkbackendles11.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "genres")
public class GenreEntity extends BaseEntity {
    @Column(nullable = false)
    private String name;
    private String description;

    public GenreEntity() {
    }

    public GenreEntity (Long id, LocalDate createDate, LocalDate editDate, String name, String description) {
        super(id, createDate, editDate);
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

