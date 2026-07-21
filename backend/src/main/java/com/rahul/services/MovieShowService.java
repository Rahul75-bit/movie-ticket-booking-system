package com.rahul.services;

import com.rahul.entities.MovieShow;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

public interface MovieShowService {
    ResponseEntity<ResponseWrapper> getAllShows();

    ResponseEntity<ResponseWrapper> getShowById(Long showId);

    ResponseEntity<ResponseWrapper> addShow(Long movieId, Long screenId, MovieShow movieShow);

    ResponseEntity<ResponseWrapper> updateShowById(Long showId, Long movieId, Long screenId, MovieShow movieShow);

    ResponseEntity<ResponseWrapper> deleteShowById(Long showId);

    ResponseEntity<ResponseWrapper> getShowsByMovieId(Long movieId);

    ResponseEntity<ResponseWrapper> getShowsByTheaterId(Long theaterId);
}
