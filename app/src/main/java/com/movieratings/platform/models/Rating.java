package com.movieratings.platform.models;

import jakarta.persistence.*;

@Entity
@Table(name = "ratings")
public class Rating {
    @EmbeddedId
    private RatingId id; // Composite key: userId + movieId

    @Column(name = "rating")
    private Double rating;

    @Column(name = "timestamp")
    private Long timestamp;

    // Movie relationship
    @ManyToOne
    @MapsId("movieId") // Binds the movieId key
    @JoinColumn(name = "movieId", referencedColumnName = "movieId")
    private Movie movie;

    public Double getRating() {
        return rating;
    }
}
