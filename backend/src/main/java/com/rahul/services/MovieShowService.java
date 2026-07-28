package com.rahul.services;

import com.rahul.dto.MovieShowDTO;
import com.rahul.entities.MovieShow;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface MovieShowService {
    Map<String, Object> getAllShowsByFilter(Map<String, Object> filter, Pageable pageable, boolean paginate);

    MovieShowDTO getShowById(Long showId);

   MovieShowDTO addShow(Long movieId, Long screenId, MovieShow movieShow);

    MovieShowDTO updateShowById(Long showId, Long movieId, Long screenId, MovieShow movieShow);

    MovieShowDTO deleteShowById(Long showId);

    MovieShowDTO getShowsByMovieId(Long movieId);

    MovieShowDTO getShowsByTheaterId(Long theaterId);
}
