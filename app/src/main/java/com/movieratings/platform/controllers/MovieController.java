package com.movieratings.platform.controllers;

import com.movieratings.platform.models.Movie;
import com.movieratings.platform.repositories.MovieRepository;
import com.movieratings.platform.utils.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/v1")
public class MovieController {
    private static final Logger logger = LoggerFactory.getLogger(MovieController.class);

    private final MovieRepository movieRepository;
    private final JwtUtil jwtUtil;

    @Value("${jwt.secret}")
    private String secretKey;

    public MovieController(MovieRepository movieRepository, JwtUtil jwtUtil) {
        this.movieRepository = movieRepository;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/movie/{id}")
    public ResponseEntity<?> getMovieById(@PathVariable Long id, @RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (!validateToken(authHeader)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).header("Cache-Control", "no-cache").build();
        }
        try {
            return movieRepository.findByMovieId(id)
                    .map(movie -> {
                        Map<String, Object> response = new HashMap<>();
                        response.put("movieId", movie.getMovieId().intValue());
                        response.put("title", movie.getTitle());
                        response.put("genres", movie.getGenres().stream().map(g -> g.getGenre()).toList());
                        return ResponseEntity.ok().header("Cache-Control", "no-cache").body(response);
                    })
                    .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).header("Cache-Control", "no-cache").body(Map.of("error", "Movie not found")));
        } catch (Exception e) {
            logger.error("Error fetching movie with id: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .header("Cache-Control", "no-cache")
                    .body(Map.of("error", "Internal server error"));
        }
    }

    @GetMapping("/movie")
    public ResponseEntity<?> getMovieByQuery(@RequestParam("id") Long id, @RequestHeader(value = "Authorization", required = false) String authHeader) {
        return getMovieById(id, authHeader);
    }

    private boolean validateToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return false;
        }
        String token = authHeader.replace("Bearer ", "");
        try {
            return jwtUtil.validateToken(token);
        } catch (Exception e) {
            logger.warn("Invalid token: {}", e.getMessage());
            return false;
        }
    }
}