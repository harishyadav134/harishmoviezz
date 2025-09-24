package com.recommender.m_recommender.model;

import java.util.List;
import java.util.ArrayList;

public class MovieDetails {
    private int id;
    private String title;
    private String tagline;
    private String overview;
    private String posterPath;
    private String releaseDate;
    private String originalLanguage;
    private Integer runtime;
    private Double voteAverage;
    private String imdbId;
    private String homepage;
    private List<String> genres;
    private String director;
    private String omdbPlot;
    private String omdbImdbRating;
    private String omdbRuntime; // Added to store OMDb runtime
    private String omdbLanguage; // Added to store OMDb language

    // Default constructor
    public MovieDetails() {
        this.genres = new ArrayList<>(); // Initialize genres to avoid null
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title != null ? title : "Untitled"; // Default to "Untitled" if null
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTagline() {
        return tagline;
    }

    public void setTagline(String tagline) {
        this.tagline = tagline;
    }

    public String getOverview() {
        return overview != null ? overview : "No overview available"; // Default message
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public String getPosterPath() {
        return posterPath; // Null is handled by frontend with fallback
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getOriginalLanguage() {
        return originalLanguage != null ? originalLanguage : "Unknown"; // Default language
    }

    public void setOriginalLanguage(String originalLanguage) {
        this.originalLanguage = originalLanguage;
    }

    public Integer getRuntime() {
        return runtime != null ? runtime : 0; // Default to 0 if null
    }

    public void setRuntime(Integer runtime) {
        this.runtime = runtime;
    }

    public Double getVoteAverage() {
        return voteAverage != null ? voteAverage : 0.0; // Default to 0.0 if null
    }

    public void setVoteAverage(Double voteAverage) {
        this.voteAverage = voteAverage;
    }

    public String getImdbId() {
        return imdbId;
    }

    public void setImdbId(String imdbId) {
        this.imdbId = imdbId;
    }

    public String getHomepage() {
        return homepage;
    }

    public void setHomepage(String homepage) {
        this.homepage = homepage;
    }

    public List<String> getGenres() {
        return genres != null ? genres : new ArrayList<>(); // Ensure non-null genres
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public String getDirector() {
        return director != null ? director : "Unknown"; // Default director
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getOmdbPlot() {
        return omdbPlot != null ? omdbPlot : "No plot available"; // Default message
    }

    public void setOmdbPlot(String omdbPlot) {
        this.omdbPlot = omdbPlot;
    }

    public String getOmdbImdbRating() {
        return omdbImdbRating != null ? omdbImdbRating : "N/A"; // Default rating
    }

    public void setOmdbImdbRating(String omdbImdbRating) {
        this.omdbImdbRating = omdbImdbRating;
    }

    public String getOmdbRuntime() {
        return omdbRuntime != null ? omdbRuntime : "0"; // Default to "0" if null
    }

    public void setOmdbRuntime(String omdbRuntime) {
        this.omdbRuntime = omdbRuntime;
    }

    public String getOmdbLanguage() {
        return omdbLanguage != null ? omdbLanguage : "Unknown"; // Default language
    }

    public void setOmdbLanguage(String omdbLanguage) {
        this.omdbLanguage = omdbLanguage;
    }
}