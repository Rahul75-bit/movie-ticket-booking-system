package com.rahul.controllers;

import com.rahul.dto.MovieShowDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.MovieShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.entities.MovieShow;
import com.rahul.response_wrapper.ResponseWrapper;
import com.rahul.services.MovieShowServiceImp;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/shows")
@CrossOrigin(origins = "http://localhost:5173")
public class MovieShowController {
	
	  @Autowired
	    private MovieShowService movieShowService;

      @Autowired
        UniversalResponse response;

//	  @GetMapping
//	  public ResponseEntity<ResponseWrapper> getAllShows() {
//	      return movieShowService.getAllShows();
//	  }

    @GetMapping
    public ResponseEntity<ResponseWrapper> getAllShows() {
        List<MovieShowDTO> movieShowDTOS =  movieShowService.getAllShows();
        return  response.send("Movie found", movieShowDTOS, HttpStatus.OK);
    }

//	  @GetMapping("/{showId}")
//	  public ResponseEntity<ResponseWrapper> getShowById(@PathVariable Long showId) {
//	      return movieShowService.getShowById(showId);
//	  }

    @GetMapping("/{showId}")
    public ResponseEntity<ResponseWrapper> getShowById(@PathVariable Long showId) {
        MovieShowDTO movieShowDTO =  movieShowService.getShowById(showId);
        return  response.send("Show founded successfully!!",movieShowDTO,HttpStatus.OK);
    }
	  
//	  @PostMapping("/movie/{movieId}/screen/{screenId}")
//	    public ResponseEntity<ResponseWrapper> addShow(
//	            @PathVariable Long movieId,
//	            @PathVariable Long screenId,
//	            @RequestBody MovieShow movieShow
//	    ) {
//	        return movieShowService.addShow(movieId, screenId, movieShow);
//	    }

        @PostMapping("/movie/{movieId}/screen/{screenId}")
        public ResponseEntity<ResponseWrapper> addShow(
                @PathVariable Long movieId,
                @PathVariable Long screenId,
                @RequestBody MovieShow movieShow
        ) {
            MovieShowDTO movieShowDTO = movieShowService.addShow(movieId, screenId, movieShow);
            return response.send("Show added successfully", movieShowDTO,HttpStatus.OK);
        }

//	  @PutMapping("/{showId}/movie/{movieId}/screen/{screenId}")
//	  public ResponseEntity<ResponseWrapper> updateShowById(
//	          @PathVariable Long showId,
//	          @PathVariable Long movieId,
//	          @PathVariable Long screenId,
//	          @RequestBody MovieShow movieShow
//	  ) {
//	      return movieShowService.updateShowById(showId, movieId, screenId, movieShow);
//	  }

        @PutMapping("/{showId}/movie/{movieId}/screen/{screenId}")
        public ResponseEntity<ResponseWrapper> updateShowById(
                @PathVariable Long showId,
                @PathVariable Long movieId,
                @PathVariable Long screenId,
                @RequestBody MovieShow movieShow
        ) {
            MovieShowDTO movieShowDTO =  movieShowService.updateShowById(showId, movieId, screenId, movieShow);
            return  response.send("Show is updated successfully",movieShowDTO,HttpStatus.OK);
        }

//	  @DeleteMapping("/{showId}")
//	  public ResponseEntity<ResponseWrapper> deleteShowById(@PathVariable Long showId) {
//	      return movieShowService.deleteShowById(showId);
//	  }

        @DeleteMapping("/{showId}")
        public ResponseEntity<ResponseWrapper> deleteShowById(@PathVariable Long showId) {
            MovieShowDTO movieShowDTO = movieShowService.deleteShowById(showId);
            return  response.send("Show deleted successfully", movieShowDTO,HttpStatus.OK);
        }

//	  @GetMapping("/movie/{movieId}")
//	  public ResponseEntity<ResponseWrapper> getShowsByMovieId(@PathVariable Long movieId) {
//	      return movieShowService.getShowsByMovieId(movieId);
//	  }

        @GetMapping("/movie/{movieId}")
        public ResponseEntity<ResponseWrapper> getShowsByMovieId(@PathVariable Long movieId) {
            MovieShowDTO movieShowDTO = movieShowService.getShowsByMovieId(movieId);
            return  response.send("Show founded with id: " + movieId, movieShowDTO, HttpStatus.OK);
        }



//	  @GetMapping("/theater/{theaterId}")
//	  public ResponseEntity<ResponseWrapper> getShowsByTheaterId(
//	          @PathVariable Long theaterId
//	  ) {
//	      return movieShowService.getShowsByTheaterId(theaterId);
//	  }


        @GetMapping("/theater/{theaterId}")
        public ResponseEntity<ResponseWrapper> getShowsByTheaterId(
                @PathVariable Long theaterId
        ) {
            MovieShowDTO movieShowDTO = movieShowService.getShowsByTheaterId(theaterId);
            return  response.send("Show founded with id: " + theaterId, movieShowDTO, HttpStatus.OK);
        }
}
