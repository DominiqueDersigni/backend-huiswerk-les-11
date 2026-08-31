package nl.novi.huiswerkbackendles11.services;

import nl.novi.huiswerkbackendles11.entities.PublisherEntity;
import nl.novi.huiswerkbackendles11.repositories.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class PublisherService {

    private final PublisherRepository publisherRepository;

    public PublisherService(PublisherRepository publisherRepository) {
        this.publisherRepository = publisherRepository;
    }

    public List<PublisherEntity> findAllPublishers() {
        return publisherRepository.findAll();
    }
    private PublisherEntity getPublisherById(Long Id) {
        Optional<PublisherEntity> result = publisherRepository.findById(Id);
        if (result.isPresent()){
            return result.get();
        }
        else {
            return null;
        }
    }
    public PublisherEntity findPublisherById(Long id) {
        return getPublisherById(id);
    }

    public PublisherEntity createPublisher(PublisherEntity publisherEntity) {
        return publisherRepository.save(publisherEntity);
    }

    public PublisherEntity updatePublisher(Long id, PublisherEntity publisherEntityInput) {
        PublisherEntity existingPublisher = getPublisherById(id);
        if (existingPublisher == null) {
            return null;
        }
        existingPublisher.setName(publisherEntityInput.getName());
        existingPublisher.setAddress(publisherEntityInput.getAddress());
        existingPublisher.setContactDetails(publisherEntityInput.getContactDetails());
        return publisherRepository.save(existingPublisher);
    }

    public void deletePublisher(Long id) {
        if (publisherRepository.existsById(id)) {
            publisherRepository.deleteById(id);
        }
    }
}