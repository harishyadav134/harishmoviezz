package com.recommender.m_recommender.controller;

import com.recommender.m_recommender.model.Movie;
import com.recommender.m_recommender.model.MovieDetails;
import com.recommender.m_recommender.service.MovieService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MovieController {

    private static final Logger logger = LoggerFactory.getLogger(MovieController.class);

    @Autowired
    private MovieService movieService;

    /**
     * Search for a movie by query string.
     * @param query The movie title to search for.
     * @return A Movie object if found, or 404 if not found, 400 if query is invalid.
     */
    @GetMapping("/search")
    public ResponseEntity<Movie> searchMovie(@RequestParam String query) {
        if (query == null || query.trim().isEmpty()) {
            logger.warn("Invalid search query: null or empty");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        try {
            Movie movie = movieService.searchMovieByQuery(query.trim());
            return movie != null ? new ResponseEntity<>(movie, HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Error searching movie for query {}: {}", query, e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Fetch movie recommendations based on movie ID.
     * @param movieId The ID of the movie to get recommendations for.
     * @return A list of Movie objects representing recommendations, or 404 if none.
     */
    @GetMapping("/recommendations/{movieId}")
    public ResponseEntity<List<Movie>> getRecommendations(@PathVariable int movieId) {
        try {
            List<Movie> recommendations = movieService.fetchRecommendations(movieId);
            return !recommendations.isEmpty() ?
                    new ResponseEntity<>(recommendations, HttpStatus.OK) :
                    new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Error fetching recommendations for movieId {}: {}", movieId, e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Fetch detailed information for a specific movie.
     * @param movieId The ID of the movie to get details for.
     * @return A MovieDetails object with comprehensive movie information, or 404 if not found.
     */
    @GetMapping("/details/{movieId}")
    public ResponseEntity<MovieDetails> getDetails(@PathVariable int movieId) {
        try {
            MovieDetails details = movieService.fetchDetails(movieId);
            return details != null ?
                    new ResponseEntity<>(details, HttpStatus.OK) :
                    new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Error fetching details for movieId {}: {}", movieId, e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}