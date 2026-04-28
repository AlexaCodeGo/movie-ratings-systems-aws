package com.movieratings.platform.services;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class MovieIngestService {
    private final JdbcTemplate jdbcTemplate;

    public MovieIngestService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void printDataStats() {
        int movieCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM movies", Integer.class);
        int genreCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM genres", Integer.class);
        int ratingCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM ratings", Integer.class);
        int tagCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM tags", Integer.class);
        int linkCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM links", Integer.class);

        System.out.println("Database contains " + movieCount + " movies.");
        System.out.println("Database contains " + genreCount + " genres.");
        System.out.println("Database contains " + ratingCount + " ratings.");
        System.out.println("Database contains " + tagCount + " tags.");
        System.out.println("Database contains " + linkCount + " links.");
    }
}