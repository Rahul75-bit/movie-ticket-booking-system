package com.rahul.controllers;



import com.rahul.dto.MovieDTO;
import com.rahul.services.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


import com.rahul.entities.Movie;
import com.rahul.response_wrapper.ResponseWrapper;



@RestController
@RequestMapping("/api/v1/admin/movies")
@CrossOrigin(origins = "http://localhost:5173")
public class MovieController {

    @Autowired
    private MovieService movieService;
    
   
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

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ResponseWrapper> addMovie(
            @RequestBody MovieDTO movieDTO
    ) {

        Movie movie = new Movie();

        movie.setTitle(movieDTO.getTitle());
        movie.setLanguage(movieDTO.getLanguage());
        movie.setDuration(movieDTO.getDuration());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setMovieImgUrl(movieDTO.getMovieImgUrl());

        return movieService.addMovie(movie);
    }
    @GetMapping
    public ResponseEntity<ResponseWrapper> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseWrapper> getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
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

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseWrapper> deleteMovieById(@PathVariable Long id) {
        return movieService.deleteMovieById(id);
    }
    
  
}