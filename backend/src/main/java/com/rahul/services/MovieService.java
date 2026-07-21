package com.rahul.services;

import com.rahul.entities.Movie;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

public interface MovieService {


    ResponseEntity<ResponseWrapper> addMovie(Movie movie);


    ResponseEntity<ResponseWrapper> getAllMovies();

    ResponseEntity<ResponseWrapper> getMovieById(Long id);

//    ResponseEntity<ResponseWrapper> updateMovieById(Movie movie, Long id);

    ResponseEntity<ResponseWrapper> updateMovieById(Movie movie, long id);

    ResponseEntity<ResponseWrapper> deleteMovieById(Long id);
}
