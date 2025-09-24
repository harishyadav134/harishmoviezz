package com.recommender.m_recommender.service;

import com.recommender.m_recommender.model.Movie;
import com.recommender.m_recommender.model.MovieDetails;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.List;

@Service
public class MovieService {

    @Value("${tmdb.api.key:5d1af7996fb3fdc3668d44e1f85050a0}")
    private String TMDB_API_KEY;

    @Value("${omdb.api.key:a466fafe}")
    private String OMDB_API_KEY;

    private static final String TMDB_BASE = "https://api.themoviedb.org/3";
    private static final String OMDB_BASE = "https://www.omdbapi.com/";
    private final RestTemplate restTemplate = new RestTemplate();

    public Movie searchMovieByQuery(String query) {
        if (query == null || query.trim().isEmpty()) {
            return null;
        }

        String url = UriComponentsBuilder.fromUriString(TMDB_BASE + "/search/movie")
                .queryParam("api_key", TMDB_API_KEY)
                .queryParam("query", query.trim())
                .queryParam("include_adult", "false")
                .toUriString();

        try {
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);
            if (response == null || response.get("results") == null || response.get("results").isEmpty()) {
                return null;
            }
            JsonNode firstResult = response.get("results").get(0);
            Movie movie = new Movie();
            movie.setId(firstResult.get("id").asInt());
            movie.setTitle(firstResult.get("title").asText());
            movie.setPosterPath(firstResult.get("poster_path").asText(null));
            movie.setReleaseDate(firstResult.get("release_date").asText(null));
            return movie;
        } catch (Exception e) {
            System.err.println("Error searching movie: " + e.getMessage());
            return null;
        }
    }

    public List<Movie> fetchRecommendations(int movieId) {
        String url = UriComponentsBuilder.fromUriString(TMDB_BASE + "/movie/" + movieId + "/recommendations")
                .queryParam("api_key", TMDB_API_KEY)
                .toUriString();

        try {
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);
            if (response == null || response.get("results") == null) {
                return new ArrayList<>();
            }
            List<Movie> recommendations = new ArrayList<>();
            for (JsonNode item : response.get("results")) {
                Movie movie = new Movie();
                movie.setId(item.get("id").asInt());
                movie.setTitle(item.get("title").asText());
                movie.setPosterPath(item.get("poster_path").asText(null));
                movie.setReleaseDate(item.get("release_date").asText(null));
                recommendations.add(movie);
            }
            return recommendations;
        } catch (Exception e) {
            System.err.println("Error fetching recommendations: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public MovieDetails fetchDetails(int movieId) {
        MovieDetails details = new MovieDetails();
        String detailsUrl = UriComponentsBuilder.fromUriString(TMDB_BASE + "/movie/" + movieId)
                .queryParam("api_key", TMDB_API_KEY)
                .toUriString();
        String creditsUrl = UriComponentsBuilder.fromUriString(TMDB_BASE + "/movie/" + movieId + "/credits")
                .queryParam("api_key", TMDB_API_KEY)
                .toUriString();
        String externalIdsUrl = UriComponentsBuilder.fromUriString(TMDB_BASE + "/movie/" + movieId + "/external_ids")
                .queryParam("api_key", TMDB_API_KEY)
                .toUriString();

        try {
            JsonNode detailsNode = restTemplate.getForObject(detailsUrl, JsonNode.class);
            if (detailsNode == null) {
                return null;
            }
            details.setId(detailsNode.get("id").asInt());
            details.setTitle(detailsNode.get("title").asText());
            details.setTagline(detailsNode.get("tagline").asText(null));
            details.setOverview(detailsNode.get("overview").asText(null));
            details.setPosterPath(detailsNode.get("poster_path").asText(null));
            details.setReleaseDate(detailsNode.get("release_date").asText(null));
            details.setOriginalLanguage(detailsNode.get("original_language").asText(null));
            details.setRuntime(detailsNode.get("runtime").asInt(0));
            details.setVoteAverage(detailsNode.get("vote_average").asDouble(0.0));
            details.setHomepage(detailsNode.get("homepage").asText(null));
            details.setGenres(detailsNode.get("genres").findValuesAsText("name"));

            JsonNode creditsNode = restTemplate.getForObject(creditsUrl, JsonNode.class);
            if (creditsNode != null && creditsNode.get("crew") != null) {
                for (JsonNode crew : creditsNode.get("crew")) {
                    if ("Director".equals(crew.get("job").asText())) {
                        details.setDirector(crew.get("name").asText());
                        break;
                    }
                }
            }

            JsonNode externalIds = restTemplate.getForObject(externalIdsUrl, JsonNode.class);
            if (externalIds != null) {
                details.setImdbId(externalIds.get("imdb_id").asText(null));
            }

            if (OMDB_API_KEY != null && !OMDB_API_KEY.isEmpty()) {
                String omdbUrl = UriComponentsBuilder.fromUriString(OMDB_BASE)
                        .queryParam("apikey", OMDB_API_KEY)
                        .queryParam("t", details.getTitle())
                        .queryParamIfPresent("y", details.getReleaseDate() != null ? 
                            java.util.Optional.of(details.getReleaseDate().substring(0, 4)) : java.util.Optional.empty())
                        .queryParam("plot", "full")
                        .toUriString();
                try {
                    JsonNode omdbNode = restTemplate.getForObject(omdbUrl, JsonNode.class);
                    if (omdbNode != null && "True".equals(omdbNode.get("Response").asText())) {
                        details.setOmdbImdbRating(omdbNode.get("imdbRating").asText(null));
                        if (details.getImdbId() == null) {
                            details.setImdbId(omdbNode.get("imdbID").asText(null));
                        }
                        if (details.getDirector() == null) {
                            details.setDirector(omdbNode.get("Director").asText(null));
                        }
                        String runtime = omdbNode.get("Runtime").asText(null);
                        if (runtime != null) {
                            details.setOmdbRuntime(runtime.replaceAll("[^0-9]", "")); // Extract numeric value
                        }
                        details.setOmdbLanguage(omdbNode.get("Language").asText(null));
                    } else {
                        System.err.println("OMDb API returned invalid response for movie: " + details.getTitle());
                    }
                } catch (Exception e) {
                    System.err.println("Error fetching OMDb data for movie " + details.getTitle() + ": " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.err.println("Error fetching movie details: " + e.getMessage());
            return null;
        }
        return details;
    }
}