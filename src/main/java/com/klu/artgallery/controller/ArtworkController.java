package com.klu.artgallery.controller;

import com.klu.artgallery.model.Artwork;
import com.klu.artgallery.repository.ArtworkRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/artworks")
@CrossOrigin(origins = "http://localhost:3000") // React frontend
public class ArtworkController {

    private final ArtworkRepository artworkRepository;

    public ArtworkController(ArtworkRepository artworkRepository) {
        this.artworkRepository = artworkRepository;
    }

    @GetMapping
    public List<Artwork> getAllArtworks() {
        return artworkRepository.findAll();
    }

    @GetMapping("/{id}")
    public Artwork getArtworkById(@PathVariable Integer id) {
        return artworkRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Artwork createArtwork(@RequestBody Artwork artwork) {
        return artworkRepository.save(artwork);
    }

    @PutMapping("/{id}")
    public Artwork updateArtwork(@PathVariable Integer id, @RequestBody Artwork artwork) {
        artwork.setId(id);
        return artworkRepository.save(artwork);
    }

    @DeleteMapping("/{id}")
    public String deleteArtwork(@PathVariable Integer id) {
        artworkRepository.deleteById(id);
        return "Deleted successfully";
    }
}