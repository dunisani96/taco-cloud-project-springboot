package com.dunisani.taco.models;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@Entity
public class Taco {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    @Size(min=5 , message="Name must be at least 5 characters long ")
    private String name;
    @ElementCollection
    @ManyToMany(targetEntity = Ingredient.class)
    @Size(min=5, message = "You must choose at least 1 ingredient")
    private List<Ingredient> ingredients = new ArrayList<>();
    private Date createdAt;

    @PrePersist
    void createdAt(){
        this.createdAt= new Date();
    }
}
