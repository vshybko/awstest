package com.example.restservice.data;

import jakarta.persistence.*;

@Entity
@Table(name = "Images")
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    @OneToOne(mappedBy = "image", cascade = CascadeType.ALL, orphanRemoval = true)
    private Metadata metadata;

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Metadata getMetadata() { return metadata; }
    public void setMetadata(Metadata metadata) {
        this.metadata = metadata;
        if (metadata != null) {
            metadata.setImage(this);
        }
    }
}
