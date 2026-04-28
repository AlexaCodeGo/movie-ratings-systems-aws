package com.movieratings.platform.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "movies") // Maps to the MovieLens movies table
public class Movie {
    @Id
    @Column(name = "movieId")
    private Long movieId;

    @Column(name = "title")
    private String title;

    // Movie-to-rating relationship
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Rating> ratings;

    // Movie-to-link relationship
    @OneToOne(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private Link link;

    // Movie-to-tag relationship
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tag> tags;

    // Movie-to-genre relationship
    @ManyToMany
    @JoinTable(
            name = "movies_genres",
            joinColumns = @JoinColumn(name = "movieId"),
            inverseJoinColumns = @JoinColumn(name = "genreId")
    )
    private List<Genre> genres;

    public Long getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public List<Genre> getGenres() {
        return genres;
    }
}
