package com.example.restservice.data;

import jakarta.persistence.*;

@Entity
@Table(name = "metadata")
public class Metadata {

    @Id
    private Integer id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Image image;

    private String author;
    private String owner;

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Image getImage() { return image; }
    public void setImage(Image image) { this.image = image; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }
}
