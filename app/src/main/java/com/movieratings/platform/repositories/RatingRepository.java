package com.movieratings.platform.repositories;

import com.movieratings.platform.models.Rating;
import com.movieratings.platform.models.RatingId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, RatingId> {
    List<Rating> findByMovie_MovieId(Long movieId);
}

