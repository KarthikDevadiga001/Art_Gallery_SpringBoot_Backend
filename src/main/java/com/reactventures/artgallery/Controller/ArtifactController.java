package com.reactventures.artgallery.Controller;


import com.reactventures.artgallery.models.Artifact;
import com.reactventures.artgallery.service.ArtifactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
import java.util.Optional;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:5173",allowCredentials = "true")
public class ArtifactController {

    @Autowired
    ArtifactService artifactService;

//    @DeleteMapping("/delete/{id}")
//    public Artifact delete(){
//        return artifactService.save();
//    }
    @PostMapping("/artifact")
    public ResponseEntity<?> addArtifact(@RequestPart Artifact artifact, @RequestPart MultipartFile image){
        try {

            Artifact savedArtifact = artifactService.addArtifact(artifact,image);
//            System.out.println("jj");
            return new ResponseEntity<>(savedArtifact, HttpStatus.CREATED);
        } catch (IOException e) {
//            System.out.println("ll");

            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/feed")
    public ResponseEntity<?> getFeed(
            @RequestParam(required = false) String lastPostId,
            @RequestParam(defaultValue = "10") int limit) {

        try {
            List<Artifact> posts = artifactService.getFeedPosts(lastPostId, limit);

            boolean hasMore = posts.size() == limit;
            Integer nextCursor = posts.isEmpty() ? null : posts.get(posts.size() - 1).getId();

            // Check if we've reached the end and need to show message
            String message = null;
            if (!hasMore && lastPostId != null) {
                message = "You've seen all the latest posts!";
            } else if (posts.isEmpty() && lastPostId == null) {
                message = "No new posts yet. Stay tuned!";
            }

            return ResponseEntity.ok(Map.of(
                    "posts", posts,
                    "hasMore", hasMore,
                    "nextCursor", nextCursor != null ? nextCursor : "",
                    "message", message != null ? message : ""
            ));
        } catch (Exception e) {
            return new ResponseEntity<>("Error fetching feed: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/imagePreview")
    public ResponseEntity<byte[]> getImagePreview(@RequestParam int id) {
        try {
            // Replace with your actual logic to get image from database
            byte[] imageData = artifactService.getImageFromDatabase(id); // Your method to fetch blob


            if (imageData != null && imageData.length > 0) {

                return ResponseEntity.ok()
                        .contentType(MediaType.IMAGE_JPEG) // or IMAGE_PNG based on your image type
                        .body(imageData);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


//    @GetMapping("/artifacts")
//    public List<Artifact> artifacts(){
//        return artifactService.getAllProducts();
//    }
//
//    @GetMapping("/artifact/${id}/image")
//    public ResponseEntity<byte[]> artifactImage(@PathVariable int id ){
//        byte[] artifactImage= artifactService.getImageById(id);
//        if(artifactImage)
//        return new ResponseEntity<>(artifactImage, HttpStatus.OK);
//    }
//
    @GetMapping("/post")
    public ResponseEntity<Artifact> artifacts(@RequestParam String id){

        int identity=Integer.valueOf(id);
        System.out.println("In /post "+ identity);
        try{
            Artifact artifact=artifactService.getArtifactsByID(identity);
            return new ResponseEntity<>(artifact ,HttpStatus.OK);

        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}