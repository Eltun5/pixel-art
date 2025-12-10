package com.pixel.pixelart.repository;

import com.pixel.pixelart.modul.Art;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ArtRepository extends JpaRepository<Art, UUID> {
}
