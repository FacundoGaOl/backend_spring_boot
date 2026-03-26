package com.kakure.backend_spring_boot.controller;

import com.kakure.backend_spring_boot.model.Movie;
import com.kakure.backend_spring_boot.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/movies")
    public List<Movie> getAllMovies(){
        return movieService.getAll();
    }

    @PostMapping("/movies")
    public Movie createdMovie(@RequestBody Movie newMovie){
        return movieService.addMovie(newMovie);
    }

    @DeleteMapping("/movies/{id}")
    public void deleteMovie(@PathVariable int id){
        movieService.deleteMovie(id);
    }
}
