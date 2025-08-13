package com.reactventures.artgallery.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name="artifact")
public class Artifact {


    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;
    private String category;
    private LocalDate date;

    private List<String> tags;
    private String imageName;
    private String uid;

    private int likes;

    private List<String> comments;
    private String imageType;
    @Lob
    private byte[] imageData;
//    public Artifact(int id){
//        if(id==1)
//    }

    public Artifact(int id, String name, String description, String category,
                    LocalDate date, String imageName, String uid, int likes,
                    String imageType, List<String> tags, List<String> comments) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.category = category;
        this.date = date;
        this.imageName = imageName;
        this.uid = uid;
        this.likes = likes;
        this.imageType = imageType;
        this.tags = tags != null ? tags : new ArrayList<>();
        this.comments = comments != null ? comments : new ArrayList<>();
        // imageData is null by default
    }
    public Artifact(byte[] imageData) {
        //only image
        this.imageData=imageData;
    }


}