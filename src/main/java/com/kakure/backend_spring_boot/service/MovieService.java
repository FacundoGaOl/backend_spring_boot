package com.kakure.backend_spring_boot.service;

import com.kakure.backend_spring_boot.model.Movie;
import com.kakure.backend_spring_boot.repository.MovieRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAll(){
        return movieRepository.findAll();
    }

    public Movie addMovie(Movie newMovie){
        return movieRepository.save(newMovie);
    }

    public void deleteMovie(int id){
        movieRepository.deleteById(id);
    }

    public List<Movie> getAllByOrder(){
        return movieRepository.findAll(Sort.by(Sort.Direction.ASC, "title"));
    }

    public Optional<Movie> findMovie(int id){
        return movieRepository.findById(id);
    }

    public Movie updateMovie(int id, Movie updatedMovie){
        Optional<Movie> foundMovie = movieRepository.findById(id);

        if(foundMovie.isPresent()){
            Movie existingMovie = foundMovie.get();

            existingMovie.setTitle(updatedMovie.getTitle());
            existingMovie.setYear(updatedMovie.getYear());
            existingMovie.setStudio(updatedMovie.getStudio());
            existingMovie.setGenre(updatedMovie.getGenre());
            existingMovie.setDuration(updatedMovie.getDuration());
            existingMovie.setRating(updatedMovie.getRating());
            existingMovie.setPoster(updatedMovie.getPoster());
            existingMovie.setSynopsis(updatedMovie.getSynopsis());

            return movieRepository.save(existingMovie);
        }

        throw new RuntimeException("Movie not found in DDBB with id: "+id);
    }
}