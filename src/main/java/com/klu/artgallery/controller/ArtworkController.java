package com.klu.artgallery.controller;

import com.klu.artgallery.model.Artwork;
import com.klu.artgallery.repository.ArtworkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artworks")
@CrossOrigin
public class ArtworkController {

    @Autowired
    private ArtworkRepository artworkRepository;

    @GetMapping
    public List<Artwork> getAllArtworks() {
        return artworkRepository.findAll();
    }

    @GetMapping("/{id}")
    public Artwork getArtworkById(@PathVariable int id) {
        return artworkRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Artwork createArtwork(@RequestBody Artwork artwork) {
        return artworkRepository.save(artwork);
    }

    @PutMapping("/{id}")
    public Artwork updateArtwork(@PathVariable int id, @RequestBody Artwork artwork) {
        artwork.setId(id);
        return artworkRepository.save(artwork);
    }

    @DeleteMapping("/{id}")
    public String deleteArtwork(@PathVariable int id) {
        artworkRepository.deleteById(id);
        return "Deleted successfully";
    }
}