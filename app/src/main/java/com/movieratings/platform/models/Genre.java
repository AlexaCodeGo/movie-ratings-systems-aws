package com.movieratings.platform.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "genres")
public class Genre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "genreId")
    private Long genreId;

    @Column(name = "genre", unique = true)
    private String genre;

    // Many-to-many movie relationship
    @ManyToMany(mappedBy = "genres")
    private List<Movie> movies;

    public String getGenre() {
        return genre;
    }
}
