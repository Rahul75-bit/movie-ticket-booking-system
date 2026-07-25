package com.rahul.services;

import com.rahul.dto.MovieDTO;
import com.rahul.entities.Movie;

import java.util.List;

public interface MovieService {


    MovieDTO addMovie(Movie movie);

    List<MovieDTO> getAllMovies();

    MovieDTO getMovieById(Long id);

    MovieDTO updateMovieById(MovieDTO movieDTO, Long id);

    MovieDTO deleteMovieById(Long id);
}
