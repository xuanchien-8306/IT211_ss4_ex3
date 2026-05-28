package com.bai_03.controller;

import com.bai_03.model.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {


    private List<Movie> getMovieList() {

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        movies.add(new Movie("M002", "Parasite", "Drama", 8.6));
        movies.add(new Movie("M003", "Interstellar", "Sci-Fi", 8.7));

        return movies;
    }

    @GetMapping("/{movieId}")
    public Movie getMovieById(@PathVariable String movieId) {

        return getMovieList()
                .stream()
                .filter(movie -> movie.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null);
    }

    @GetMapping
    public List<Movie> getMoviesByGenre(
            @RequestParam String genre) {

        return getMovieList()
                .stream()
                .filter(movie -> movie.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}
