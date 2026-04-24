package com.hitema.sakila.repositories;

import com.hitema.sakila.entities.Picture;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PictureRepository extends JpaRepository<Picture, Integer> {
    Optional<Picture> findByTypeAndEntityId(String type, Integer entityId);
}