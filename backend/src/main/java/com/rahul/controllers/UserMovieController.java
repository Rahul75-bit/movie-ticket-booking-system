package com.rahul.controllers;

import com.rahul.dto.MovieDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rahul.response_wrapper.ResponseWrapper;
import com.rahul.services.MovieServiceImp;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/movies")
@CrossOrigin(origins = "http://localhost:5173")
public class UserMovieController {

    @Autowired
    private MovieService movieService;

    @Autowired
    UniversalResponse response;

    @GetMapping
    public ResponseEntity<ResponseWrapper> getAllMoviesByFilter
            (@RequestBody Map<String, Object> filter, Pageable pageable, @RequestParam(defaultValue = "true") boolean paginate) {

        Map<String, Object> movieDTOS = movieService.getAllMoviesByFilter(filter, pageable, paginate);
        return response.send("Movies founded", movieDTOS, HttpStatus.FOUND);
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<ResponseWrapper> getMovieById(@PathVariable Long id) {
//        return movieService.getMovieById(id);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseWrapper> getMovieById(@PathVariable Long id) {
        MovieDTO movieDTO = movieService.getMovieById(id);
        return response.send("Movie found with id" + id, movieDTO, HttpStatus.OK);
    }
}