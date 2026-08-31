package nl.novi.huiswerkbackendles11.controllers;

import nl.novi.huiswerkbackendles11.entities.GenreEntity;
import nl.novi.huiswerkbackendles11.entities.PublisherEntity;
import nl.novi.huiswerkbackendles11.services.GenreService;
import nl.novi.huiswerkbackendles11.services.PublisherService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/publishers")
public class PublisherController {

    private final PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping
    public List<PublisherEntity> findAllPublishers() {
        return publisherService.findAllPublishers();
    }

    @GetMapping("/{id}")
    public PublisherEntity findPublisherById(@PathVariable Long id) {
        return publisherService.findPublisherById(id);
    }

    @PostMapping
    public PublisherEntity createPublisher(@RequestBody PublisherEntity publisherEntity) {
        return publisherService.createPublisher(publisherEntity);
    }

    @PutMapping("/{id}")
    public PublisherEntity updatePublisher(@PathVariable Long id, @RequestBody PublisherEntity publisherEntity) {
        return publisherService.updatePublisher(id, publisherEntity);
    }

    @DeleteMapping("/{id}")
    public void deletePublisher(@PathVariable Long id) {
       publisherService.deletePublisher(id);
    }
}