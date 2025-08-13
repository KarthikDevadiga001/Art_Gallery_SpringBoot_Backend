package com.reactventures.artgallery.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;


@Entity
@Table(name = "artuserauth")
@Data
public class User {
    @Id
    private String username;
    private String email="not specified";
    private String password;
    private String role="USER";

}
