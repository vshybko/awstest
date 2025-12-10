package com.example.restservice;

import com.example.restservice.model.Image;
import com.example.restservice.services.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/image")
public class ImageController {
    @Autowired
    private final ImageService imageService;

    public ImageController(ImageService imageService)
    {
        this.imageService = imageService;
    }

    @GetMapping
    public ResponseEntity<Image> getImage(@RequestParam("name") String imageName)
    {
        return new ResponseEntity<>(imageService.getImage(imageName), HttpStatus.OK);
    }

    @GetMapping("/random")
    public ResponseEntity<Image> getRandomImage()
    {
        return new ResponseEntity<>(imageService.getRandomImage(), HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<Image> saveImage(@RequestBody Image image)
    {
        return new ResponseEntity<>(imageService.saveImage(image), HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteImage(@RequestParam("name") String imageName)
    {
        imageService.deleteImage(imageName);
        return ResponseEntity.noContent().build();
    }
}
