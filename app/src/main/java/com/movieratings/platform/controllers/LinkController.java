package com.movieratings.platform.controllers;

import com.movieratings.platform.models.Link;
import com.movieratings.platform.repositories.LinkRepository;
import com.movieratings.platform.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/v1")
public class LinkController {
    private final LinkRepository linkRepository;
    private final JwtUtil jwtUtil;

    @Value("${jwt.secret}")
    private String secretKey;

    public LinkController(LinkRepository linkRepository, JwtUtil jwtUtil) {
        this.linkRepository = linkRepository;
        this.jwtUtil = jwtUtil;
    }

    @GetMapping("/link/{movieId}")
    public ResponseEntity<?> getLinkByMovieId(@PathVariable Long movieId, @RequestHeader(value = "Authorization", required = false) String authHeader) {
        // Validate JWT token
        if (!validateToken(authHeader)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .header("Cache-Control", "no-cache")
                    .body(Map.of("error", "Show Valid Token"));
        }

        try {
            // Query movie link metadata
            return linkRepository.findByMovieMovieId(movieId)
                    .map(link -> {
                        Map<String, Object> response = new HashMap<>();
                        response.put("movieId", link.getMovie().getMovieId().intValue());
                        response.put("imdbId", link.getImdbId());
                        response.put("tmdbId", link.getTmdbId());
                        return ResponseEntity.ok()
                                .header("Cache-Control", "no-cache")
                                .body(response);
                    })
                    .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .header("Cache-Control", "no-cache")
                            .body(Map.of("error", "Movie not found")));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .header("Cache-Control", "no-cache")
                    .body(Map.of("error", "Internal server error"));
        }
    }

    private boolean validateToken(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return false;
        }
        String token = authHeader.replace("Bearer ", "");
        try {
            return jwtUtil.validateToken(token);
        } catch (Exception e) {
            return false;
        }
    }
}