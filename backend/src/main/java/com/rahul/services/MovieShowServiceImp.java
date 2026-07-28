package com.rahul.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.rahul.dto.MovieDTO;
import com.rahul.dto.MovieShowDTO;
import com.rahul.globalExceptionHandling.CustomException;
import com.rahul.util.CustomQuerySpecification;
import org.modelmapper.ModelMapper;
import org.modelmapper.internal.util.CopyOnWriteLinkedHashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.rahul.entities.Movie;
import com.rahul.entities.MovieShow;
import com.rahul.entities.Screen;
import com.rahul.repositories.MovieRepository;
import com.rahul.repositories.MoviesShowRepository;
import com.rahul.repositories.ScreenRepository;
import com.rahul.response_wrapper.ResponseWrapper;
import com.rahul.response_wrapper.UniversalResponse;

@Service
public class MovieShowServiceImp implements MovieShowService {

    @Autowired
    private MoviesShowRepository movieShowRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private UniversalResponse response;

    ModelMapper modelMapper = new ModelMapper();


    @Override
//	    public ResponseEntity<ResponseWrapper> addShow(
//	            Long movieId,
//	            Long screenId,
//	            MovieShow movieShow
//	    ) {
//	        Optional<Movie> movieOptional = movieRepository.findById(movieId);
//
//	        if (movieOptional.isEmpty()) {
//	            return response.send("Movie not found with id " + movieId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        Optional<Screen> screenOptional = screenRepository.findById(screenId);
//
//	        if (screenOptional.isEmpty()) {
//	            return response.send("Screen not found with id " + screenId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        movieShow.setMovie(movieOptional.get());
//	        movieShow.setScreen(screenOptional.get());
//
//	        MovieShow savedShow = movieShowRepository.save(movieShow);
//
//	        return response.send("Show added successfully", savedShow, HttpStatus.OK);
//	    }


    public MovieShowDTO addShow(
            Long movieId,
            Long screenId,
            MovieShow movieShow
    ) {
        MovieShowDTO movieShowDTO = new MovieShowDTO();
        Optional<Movie> movieOptional = movieRepository.findById(movieId);

        if (movieOptional.isEmpty()) {
            throw new CustomException("please add movie first", HttpStatus.NOT_FOUND);
        }

        Optional<Screen> screenOptional = screenRepository.findById(screenId);

        if (screenOptional.isEmpty()) {
            throw new CustomException("please add show first", HttpStatus.NOT_FOUND);
        }

        movieShow.setMovie(movieOptional.get());
        movieShow.setScreen(screenOptional.get());

        MovieShow savedShow = movieShowRepository.save(movieShow);

        movieShowDTO = modelMapper.map(savedShow, MovieShowDTO.class);
        return movieShowDTO;


    }


    @Override
//	    public ResponseEntity<ResponseWrapper> getAllShows() {
//	        return response.send(
//	                "Shows found successfully",
//	                movieShowRepository.findAll(),
//	                HttpStatus.OK
//	        );
//	    }

    public Map<String, Object> getAllShowsByFilter(Map<String, Object> filter, Pageable pageable, boolean paginate) {

        Page<MovieShow> moviePage;
        List<MovieShow> movieShows;
        List<MovieShowDTO> movieShowDTOS = new ArrayList<>();
        long totalElements;

        CustomQuerySpecification<MovieShow> querySpecification = CustomQuerySpecification.getInstance(filter);

        if (paginate) {
            moviePage = movieShowRepository.findAll(querySpecification, pageable);
            movieShows = moviePage.getContent();
            totalElements = moviePage.getTotalElements();
        } else {
            movieShows = movieShowRepository.findAll(querySpecification);
            totalElements = movieShows.size();
        }

        List<MovieShow> existingMovieShows = movieShowRepository.findAll();
        if (!existingMovieShows.isEmpty()) {
            for (MovieShow movieShow : existingMovieShows) {
                MovieShowDTO movieShowDTO = modelMapper.map(movieShow, MovieShowDTO.class);

                movieShowDTOS.add(movieShowDTO);
            }

        } else {
            throw new CustomException("Please add movie", HttpStatus.NOT_FOUND);
        }


        Map<String, Object> map = new CopyOnWriteLinkedHashMap<>();
        map.put("movieShowDTOS", movieShowDTOS);
        map.put("total elements", totalElements);
        return map;
    }


    @Override
//	    public ResponseEntity<ResponseWrapper> getShowById(Long showId) {
//	        Optional<MovieShow> existingShow = movieShowRepository.findById(showId);
//
//	        if (existingShow.isPresent()) {
//	            return response.send("Show found successfully", existingShow.get(), HttpStatus.OK);
//	        }
//
//	        return response.send("Show not found with id " + showId, null, HttpStatus.NOT_FOUND);
//	    }

    public MovieShowDTO getShowById(Long showId) {
        MovieShowDTO movieShowDTO = new MovieShowDTO();
        Optional<MovieShow> existingShow = movieShowRepository.findById(showId);

        if (existingShow.isPresent()) {
            MovieShow show = existingShow.get();
            movieShowDTO = modelMapper.map(show, MovieShowDTO.class);

        } else {
            throw new CustomException("Movie not exists with this id: " + showId, HttpStatus.NOT_FOUND);
        }

        return movieShowDTO;
    }


    @Override
//	    public ResponseEntity<ResponseWrapper> updateShowById(
//	            Long showId,
//	            Long movieId,
//	            Long screenId,
//	            MovieShow movieShow
//	    ) {
//	        Optional<MovieShow> existingShowOptional = movieShowRepository.findById(showId);
//
//	        if (existingShowOptional.isEmpty()) {
//	            return response.send("Show not found with id " + showId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        Optional<Movie> movieOptional = movieRepository.findById(movieId);
//
//	        if (movieOptional.isEmpty()) {
//	            return response.send("Movie not found with id " + movieId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        Optional<Screen> screenOptional = screenRepository.findById(screenId);
//
//	        if (screenOptional.isEmpty()) {
//	            return response.send("Screen not found with id " + screenId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        MovieShow existingShow = existingShowOptional.get();
//
//	        existingShow.setShowDate(movieShow.getShowDate());
//	        existingShow.setShowTime(movieShow.getShowTime());
//	        existingShow.setTicketPrice(movieShow.getTicketPrice());
//	        existingShow.setMovie(movieOptional.get());
//	        existingShow.setScreen(screenOptional.get());
//
//	        MovieShow updatedShow = movieShowRepository.save(existingShow);
//
//	        return response.send("Show updated successfully", updatedShow, HttpStatus.OK);
//	    }

    public MovieShowDTO updateShowById(
            Long showId,
            Long movieId,
            Long screenId,
            MovieShow movieShow
    ) {

        MovieShowDTO movieShowDTO = new MovieShowDTO();
        Optional<MovieShow> existingShowOptional = movieShowRepository.findById(showId);

        if (existingShowOptional.isEmpty()) {
            throw new CustomException("Show not found with id " + showId, HttpStatus.NOT_FOUND);
        }

        Optional<Movie> movieOptional = movieRepository.findById(movieId);

        if (movieOptional.isEmpty()) {
            throw new CustomException("Movie not found with id " + movieId, HttpStatus.NOT_FOUND);
        }

        Optional<Screen> screenOptional = screenRepository.findById(screenId);

        if (screenOptional.isEmpty()) {
            throw new CustomException("Screen not found with id " + screenId, HttpStatus.NOT_FOUND);
        }

        MovieShow existingShow = existingShowOptional.get();

        existingShow.setShowDate(movieShow.getShowDate());
        existingShow.setShowTime(movieShow.getShowTime());
        existingShow.setTicketPrice(movieShow.getTicketPrice());
        existingShow.setMovie(movieOptional.get());
        existingShow.setScreen(screenOptional.get());

        MovieShow updatedShow = movieShowRepository.save(existingShow);

        movieShowDTO = modelMapper.map(updatedShow, MovieShowDTO.class);
        return movieShowDTO;
    }


    @Override
//	    public ResponseEntity<ResponseWrapper> deleteShowById(Long showId) {
//	        Optional<MovieShow> existingShow = movieShowRepository.findById(showId);
//
//	        if (existingShow.isPresent()) {
//	            MovieShow show = existingShow.get();
//
//	            movieShowRepository.deleteById(showId);
//
//	            return response.send("Show deleted successfully", show, HttpStatus.OK);
//	        }
//
//	        return response.send("Show not found with id " + showId, null, HttpStatus.NOT_FOUND);
//	    }

    public MovieShowDTO deleteShowById(Long showId) {

        MovieShowDTO movieShowDTO = new MovieShowDTO();
        Optional<MovieShow> existingShow = movieShowRepository.findById(showId);

        if (existingShow.isPresent()) {
            MovieShow show = existingShow.get();

            movieShowRepository.deleteById(showId);
            movieShowDTO = modelMapper.map(show, MovieShowDTO.class);

        } else {
            throw new CustomException("Please enter correct shoow id", HttpStatus.NOT_FOUND);
        }

        return movieShowDTO;
    }

    @Override
//	    public ResponseEntity<ResponseWrapper> getShowsByMovieId(Long movieId)
//	    {
//	        return response.send(
//	                "Shows found successfully",
//	                movieShowRepository.findByMovieMovieId(movieId),
//	                HttpStatus.OK
//	        );
//	    }


    public MovieShowDTO getShowsByMovieId(Long movieId) {
        MovieShowDTO movieShowDTO = new MovieShowDTO();
        Optional<MovieShow> movieShow = movieShowRepository.findById(movieId);
        if (movieShow.isPresent()) {
            MovieShow show = movieShow.get();
            movieShowDTO = modelMapper.map(show, MovieShowDTO.class);


        } else {
            throw new CustomException("Please enter correct movie id", HttpStatus.NOT_FOUND);
        }
        return movieShowDTO;

    }

    @Override
//	    public ResponseEntity<ResponseWrapper> getShowsByTheaterId(Long theaterId) {
//	        return response.send(
//	                "Shows found successfully",
//	                movieShowRepository.findByScreenTheaterTheaterId(theaterId),
//	                HttpStatus.OK
//	        );
//	    }

    public MovieShowDTO getShowsByTheaterId(Long theaterId) {
        MovieShowDTO movieShowDTO = new MovieShowDTO();
        Optional<MovieShow> movieShow = movieShowRepository.findById(theaterId);
        if (movieShow.isPresent()) {
            MovieShow show = movieShow.get();
            movieShowDTO = modelMapper.map(show, MovieShowDTO.class);

        } else {
            throw new CustomException("Please enter correct theater id", HttpStatus.NOT_FOUND);
        }
        return movieShowDTO;

    }

}
