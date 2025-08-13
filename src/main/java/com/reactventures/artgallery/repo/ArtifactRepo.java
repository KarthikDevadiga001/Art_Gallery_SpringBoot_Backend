package com.reactventures.artgallery.repo;

import com.reactventures.artgallery.models.Artifact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface ArtifactRepo extends JpaRepository<Artifact,Integer> {

    List<Artifact> findByCategory(String category);

    @Query("SELECT new com.reactventures.artgallery.models.Artifact(a.id, a.name, a.description, a.category, a.date, a.imageName, a.uid, a.likes, a.imageType, a.tags, a.comments) " +
            "FROM Artifact a WHERE a.id = :id")
    Artifact findWithoutImageById(int id);

    @Query("SELECT new com.reactventures.artgallery.models.Artifact(a.id, a.name, a.description, a.category, a.date, a.imageName, a.uid, a.likes, a.imageType, a.tags, a.comments) " +
            "FROM Artifact a")
    List<Artifact> findAllWithoutImageData();
    @Query(value = "SELECT lo_get(image_data) FROM artifact WHERE id = :id", nativeQuery = true)
    byte[] findImageDataByID(int id);


}
