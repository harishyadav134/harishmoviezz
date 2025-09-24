package com.recommender.m_recommender.model;

public class Movie {
    private int id;
    private String title;
    private String posterPath;
    private String releaseDate;

    // Default constructor
    public Movie() {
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

    public String getPosterPath() {
        return posterPath; // Null is handled by frontend with fallback
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    public String getReleaseDate() {
        return releaseDate != null ? releaseDate : "Unknown"; // Default to "Unknown" if null
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }
}