package nl.novi.huiswerkbackendles11.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@MappedSuperclass
public class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate createDate;
    private LocalDate editDate;

    public BaseEntity() {
    }

    public BaseEntity(Long id, LocalDate createDate, LocalDate editDate) {
        this.id = id;
        this.createDate = createDate;
        this.editDate = editDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }

    public LocalDate getEditDate() {
        return editDate;
    }

    public void setEditDate(LocalDate editDate) {
        this.editDate = editDate;
    }

    @PrePersist
    private void onCreate() {
        this.createDate = LocalDate.now();
        this.editDate = LocalDate.now();
    }

    @PreUpdate
    private void onUpdate() {
        this.editDate = LocalDate.now();
    }

}
