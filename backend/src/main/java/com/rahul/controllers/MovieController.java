package com.rahul.controllers;


import com.rahul.dto.MovieDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import com.rahul.response_wrapper.ResponseWrapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/movies")
@CrossOrigin(origins = "http://localhost:5173")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @Autowired
    UniversalResponse response;


    private final String uploadDir =
            System.getProperty("user.dir") + "/uploads/images/";

//    @PostMapping()
//    public ResponseEntity<ResponseWrapper> addMovie(
//            @RequestPart String movie,
//            @RequestPart("movieImage") MultipartFile movieImage
//    ) throws Exception {
//
//        ObjectMapper mapper = new ObjectMapper();
//        Movie movie = mapper.readValue(movieObject, Movie.class);
//
//        File folder = new File(uploadDir);
//        if (!folder.exists()) {
//            folder.mkdirs();
//        }
//
//        String fileName = System.currentTimeMillis() + "_" + movieImage.getOriginalFilename();
//
//        Path path = Paths.get(uploadDir + fileName);
//        Files.write(path, movieImage.getBytes());
//
//        movie.setMovieImgUrl(fileName);
//
//        return movieService.addMovie(movie);
//    }

//    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
//    public ResponseEntity<ResponseWrapper> addMovie(@RequestBody MovieDTO movieDTO)
//    {
//        return response.send("Movie added successfully !!",movieDTO, HttpStatus.OK);
//    }


    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseWrapper> addMovie(@RequestBody MovieDTO movieDTO) {
        MovieDTO movieDTO1 = movieService.addMovie(movieDTO);
        return response.send("Movie added successfully !!", movieDTO1, HttpStatus.OK);
    }

    @PostMapping("/getAllMoviesByFilter")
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
//    @PutMapping("/{id}")
//    public ResponseEntity<ResponseWrapper> updateMovieById(
//            @PathVariable Long id,
//            @RequestPart("movieObject") String movieObject,
//            @RequestPart(value = "movieImage", required = false) MultipartFile movieImage
//    ) throws Exception {
//
//        ObjectMapper mapper = new ObjectMapper();
//        Movie movie = mapper.readValue(movieObject, Movie.class);
//
//        if (movieImage != null && !movieImage.isEmpty()) {
//            File folder = new File(uploadDir);
//            if (!folder.exists()) {
//                folder.mkdirs();
//            }
//
//            String fileName = System.currentTimeMillis() + "_" + movieImage.getOriginalFilename();
//
//            Path path = Paths.get(uploadDir + fileName);
//            Files.write(path, movieImage.getBytes());
//
//            movie.setMovieImgUrl(fileName);
//        }
//
//        return movieService.updateMovieById(movie, id);
//    }


    @PutMapping("/{id}")
    public ResponseEntity<MovieDTO> updateMovieById(
            @PathVariable Long id,
            @RequestBody MovieDTO movieDTO) {

        MovieDTO updatedMovie = movieService.updateMovieById(movieDTO, id);

        return ResponseEntity.ok(updatedMovie);
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<ResponseWrapper> deleteMovieById(@PathVariable Long id) {
//        return movieService.deleteMovieById(id);
//    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseWrapper> deleteMovieById(@PathVariable Long id) {
        MovieDTO movieDTO = movieService.deleteMovieById(id);
        return response.send("Movie deleted with id: " + id, movieDTO, HttpStatus.OK);
    }


}