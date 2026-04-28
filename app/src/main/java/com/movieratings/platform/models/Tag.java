package com.movieratings.platform.models;

import jakarta.persistence.*;

@Entity
@Table(name = "tags")
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "userId")
    private Long userId;

    @Column(name = "tag")
    private String tag;

    @Column(name = "timestamp")
    private Long timestamp;

    // Movie relationship
    @ManyToOne
    @JoinColumn(name = "movieId")
    private Movie movie;
}
