package com.rahul.services;

import com.rahul.dto.MovieDTO;
import com.rahul.entities.Movie;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;

public interface MovieService {


    MovieDTO addMovie(MovieDTO movieDTO);

    Map<String, Object> getAllMoviesByFilter(Map<String, Object> filter, Pageable pageable, boolean paginate);

    MovieDTO getMovieById(Long id);

    MovieDTO updateMovieById(MovieDTO movieDTO, Long id);

    MovieDTO deleteMovieById(Long id);
}
