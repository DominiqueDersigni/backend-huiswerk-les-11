package nl.novi.huiswerkbackendles11.entities;

import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
@Table(name = "publishers")
public class PublisherEntity extends BaseEntity{
    @Column(nullable = false)
    private String name;
    private String address;
    private String contactDetails;

    public PublisherEntity() {

    }
    public PublisherEntity(Long id, LocalDate createDate, LocalDate editDate, String name, String address, String contactDetails) {
        super(id, createDate, editDate);
        this.name = name;
        this.address = address;
        this.contactDetails = contactDetails;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public void setContactDetails(String contactDetails) {
        this.contactDetails = contactDetails;
    }
}