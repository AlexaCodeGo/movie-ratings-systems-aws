package com.movieratings.platform.models;

import jakarta.persistence.*;

@Entity
@Table(name = "links")
public class Link {
    @Id
    @Column(name = "movieId")
    private Long movieId;

    @Column(name = "imdbId")
    private String imdbId;

    @Column(name = "tmdbId")
    private String tmdbId;

    // Movie relationship
    @OneToOne
    @MapsId
    @JoinColumn(name = "movieId")
    private Movie movie;

    public String getImdbId() {
        return imdbId;
    }

    public String getTmdbId() {
        return tmdbId;
    }

    public Movie getMovie() {
        return movie;
    }
}
