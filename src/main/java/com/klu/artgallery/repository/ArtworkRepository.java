package com.klu.artgallery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.artgallery.model.Artwork;

public interface ArtworkRepository extends JpaRepository<Artwork, Integer> {
}