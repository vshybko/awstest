package com.example.restservice.services;

import com.example.restservice.exceptions.ImageNotFoundException;
import com.example.restservice.model.Image;
import com.example.restservice.model.Metadata;
import com.example.restservice.repositories.ImagesRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class ImageService {
    @Autowired
    private final ImagesRepository imagesRepository;

    public ImageService(ImagesRepository imagesRepository)
    {
        this.imagesRepository = imagesRepository;
    }

    public Image getImage(String imageName) throws ImageNotFoundException
    {
        Optional<com.example.restservice.data.Image> imageData = imagesRepository.findByName(imageName);
        if (imageData.isPresent()) {
            com.example.restservice.data.Image tmpImageData = imageData.get();
            return new Image(tmpImageData.getId(), tmpImageData.getName(),
                    new Metadata(tmpImageData.getMetadata().getAuthor(), tmpImageData.getMetadata().getOwner()));
        } else {
            throw new ImageNotFoundException();
        }
    }

    public Image getRandomImage() throws ImageNotFoundException
    {
        List<com.example.restservice.data.Image> images = imagesRepository.findAll();
        if (!images.isEmpty()) {
            int randomNum = ThreadLocalRandom.current().nextInt(0, images.size());
            com.example.restservice.data.Image tmpImageData = images.get(randomNum);
            return new Image(tmpImageData.getId(), tmpImageData.getName(),
                    new Metadata(tmpImageData.getMetadata().getAuthor(), tmpImageData.getMetadata().getOwner()));
        } else {
            throw new ImageNotFoundException();
        }
    }

    @Transactional
    public Image saveImage(Image image)
    {
        com.example.restservice.data.Image imageToSave = new com.example.restservice.data.Image();
        imageToSave.setName(image.name());
        com.example.restservice.data.Metadata metadataToSave = new com.example.restservice.data.Metadata();
        metadataToSave.setAuthor(image.metadata().author());
        metadataToSave.setOwner(image.metadata().owner());
        imageToSave.setMetadata(metadataToSave);
        com.example.restservice.data.Image savedImage = imagesRepository.save(imageToSave);
        return new Image(savedImage.getId(), savedImage.getName(),
                new Metadata(savedImage.getMetadata().getAuthor(), savedImage.getMetadata().getOwner()) );
    }

    @Transactional
    public void deleteImage(String imageName)
    {
        Optional<com.example.restservice.data.Image> imageData = imagesRepository.findByName(imageName);
        if (imageData.isPresent()) {
            com.example.restservice.data.Image tmpImageData = imageData.get();
            imagesRepository.delete(tmpImageData);
        } else {
            throw new ImageNotFoundException();
        }
    }
}
