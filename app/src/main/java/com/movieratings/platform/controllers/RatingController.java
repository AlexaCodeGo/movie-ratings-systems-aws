package com.movieratings.platform.controllers;

import com.movieratings.platform.models.Rating;
import com.movieratings.platform.repositories.RatingRepository;
import com.movieratings.platform.utils.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/v1")
public class RatingController {
    private final RatingRepository ratingRepository;
    private final JwtUtil jwtUtil;

    @Value("${jwt.secret}")
    private String secretKey;

    public RatingController(RatingRepository ratingRepository, JwtUtil jwtUtil) {
        this.ratingRepository = ratingRepository;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/rating/{movieId}")
    public ResponseEntity<?> getMovieRating(@PathVariable Long movieId, @RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (!validateToken(authHeader)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        try {
            List<Rating> ratings = ratingRepository.findByMovie_MovieId(movieId);
            if (ratings.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "No ratings found for this movie"));
            }

            double averageRating = ratings.stream()
                    .map(Rating::getRating)
                    .filter(Objects::nonNull)
                    .mapToDouble(Double::doubleValue)
                    .average()
                    .orElse(0.0);

            return ResponseEntity.ok(Map.of("movieId", movieId.intValue(), "average_rating", averageRating));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Internal server error"));
        }
    }

    private boolean validateToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return false;
        }
        String token = authHeader.replace("Bearer ", "");
        try {
            return jwtUtil.validateToken(token); // Validate token only
        } catch (Exception e) {
            return false;
        }
    }
}