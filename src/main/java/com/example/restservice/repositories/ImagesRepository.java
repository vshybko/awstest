package com.example.restservice.repositories;

import com.example.restservice.data.Image;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface ImagesRepository extends Repository<Image, Integer>
{
    Optional<Image> findByName(String name);
    Image save(Image image);
    void delete(Image image);
    List<Image> findAll();
}
