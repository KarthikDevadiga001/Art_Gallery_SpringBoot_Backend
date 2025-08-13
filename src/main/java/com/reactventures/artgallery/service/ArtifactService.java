package com.reactventures.artgallery.service;


import com.reactventures.artgallery.models.Artifact;
import com.reactventures.artgallery.repo.ArtifactRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ArtifactService {
    @Autowired
    ArtifactRepo repo;

    public Artifact getArtifactsByID(int id) {
        return  repo.findWithoutImageById(id);
    }

    public Artifact addArtifact(Artifact artifact, MultipartFile image) throws IOException {
        artifact.setImageName(image.getName());
        artifact.setImageType(image.getContentType());
        artifact.setImageData(image.getBytes());
        return repo.save(artifact);
    }

    public List<Artifact> getFeedPosts(String lastPostId, int limit) {
        // Custom query selecting only non-blob fields
        return repo.findAllWithoutImageData();
    }

    public byte[] getImageFromDatabase(int id){
        return repo.findImageDataByID(id);
    }

}
