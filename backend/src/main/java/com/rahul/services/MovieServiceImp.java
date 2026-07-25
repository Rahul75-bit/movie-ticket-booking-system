package com.rahul.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.rahul.dto.MovieDTO;
import com.rahul.globalExceptionHandling.CustomException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;


import org.springframework.stereotype.Service;


import com.rahul.entities.Movie;
import com.rahul.repositories.MovieRepository;

import com.rahul.response_wrapper.UniversalResponse;


@Service
public class MovieServiceImp implements MovieService {
	
	@Autowired
	MovieRepository movieRepository;
	
	@Autowired
	UniversalResponse response;
	
	
	ModelMapper modelMapper = new ModelMapper();

    @Override
//	public ResponseEntity<ResponseWrapper> addMovie(Movie movie)
//	{
//		Movie savedMovie=movieRepository.save(movie);
//		return response.send("Movie Saved", savedMovie, HttpStatus.OK);
//	}



//    public ResponseEntity<ResponseWrapper> addMovie(Movie movie) {
//
//        Movie savedMovie = movieRepository.save(movie);
//
//        return response.send(
//                "Movie saved successfully",
//                savedMovie,
//                HttpStatus.CREATED
//        );
//    }


    public MovieDTO addMovie(Movie movie)
    {

        MovieDTO movieDTO = new MovieDTO();

        Movie movies = new Movie();

        movies.setTitle(movieDTO.getTitle());
        movies.setLanguage(movieDTO.getLanguage());
        movies.setDuration(movieDTO.getDuration());
        movies.setReleaseDate(movieDTO.getReleaseDate());
        movies.setMovieImgUrl(movieDTO.getMovieImgUrl());

        Movie addedMovie = movieRepository.save(movies);

        movieDTO = modelMapper.map(addedMovie,MovieDTO.class);

        return movieDTO;
    }
//


//	@Override
//	public ResponseEntity<ResponseWrapper> getAllMovies()
//	{
//	    return response.send(
//	            "Following Movies are Found",
//	            movieRepository.findAll(),
//	            HttpStatus.OK
//	    );
//	}

    @Override
    public List<MovieDTO> getAllMovies()
    {
            List<MovieDTO> movieDTOS = new ArrayList<>();
            List<Movie> movieList =  movieRepository.findAll();
          if (!movieList.isEmpty())
          {
             for ( Movie movie : movieList)
             {
                 MovieDTO movieDTO = modelMapper.map(movie, MovieDTO.class);

                 movieDTOS.add(movieDTO);
             }
          }
         return movieDTOS;
    }


    @Override
//    public MovieDTO updateMovieById(Movie movie, long id)
//	{
//        MovieDTO movieDTO = new MovieDTO();
//		Optional<Movie>	existingMovie=movieRepository.findById(id);
//		if(existingMovie.isPresent())
//		{
//
//			Movie updatedMovie = existingMovie.get();
//
//	        updatedMovie.setTitle(movie.getTitle());
//	        updatedMovie.setGenre(movie.getGenre());
//	        updatedMovie.setLanguage(movie.getLanguage());
//	        updatedMovie.setDuration(movie.getDuration());
//	        updatedMovie.setDescription(movie.getDescription());
//
//	        updatedMovie.setReleaseDate(movie.getReleaseDate());
//	        updatedMovie.setMovieImgUrl(movie.getMovieImgUrl());
//
//	        Movie savedMovie = movieRepository.save(updatedMovie);
//            movieDTO = modelMapper.map(savedMovie, MovieDTO.class);
//
//	    }
//	    else
//	    {
//	        throw  new CustomException("Movie not exists with id : " + id, HttpStatus.NOT_FOUND);
//	    }
//
//        return movieDTO;
//
//	}


    public MovieDTO updateMovieById(MovieDTO movieDTO, Long id) {

        Optional<Movie> existingMovie = movieRepository.findById(id);

        if (existingMovie.isPresent()) {

            Movie updatedMovie = existingMovie.get();

            updatedMovie.setTitle(movieDTO.getTitle());
            updatedMovie.setLanguage(movieDTO.getLanguage());
            updatedMovie.setDuration(movieDTO.getDuration());
            updatedMovie.setReleaseDate(movieDTO.getReleaseDate());
            updatedMovie.setMovieImgUrl(movieDTO.getMovieImgUrl());

            Movie savedMovie = movieRepository.save(updatedMovie);

            return modelMapper.map(savedMovie, MovieDTO.class);

        }
        else
        {
            throw new CustomException("Movie not exists with id : " + id,HttpStatus.NOT_FOUND);
        }
    }

    @Override
	public MovieDTO deleteMovieById(Long id)
	{
        MovieDTO movieDTO;
		Optional<Movie> existingMovie = movieRepository.findById(id);

		if(existingMovie.isPresent())
		{
			Movie movie = existingMovie.get();

			movieRepository.deleteById(id);

            movieDTO = modelMapper.map(movie, MovieDTO.class);


		}
		else
		{
            throw  new CustomException("Movie not exists with id : " + id, HttpStatus.NOT_FOUND);
		}

        return movieDTO;
	}

    @Override
	public MovieDTO getMovieById(Long id)
	{
            MovieDTO movieDTO = new MovieDTO();
	    	Optional<Movie> existingMovie = movieRepository.findById(id);

		if(existingMovie.isPresent())
		{
			Movie movie = existingMovie.get();

			movieDTO = modelMapper.map(movie,MovieDTO.class);
		}
		else
		{
            throw  new CustomException("Movie not exists with id : " + id, HttpStatus.NOT_FOUND);
		}
        return movieDTO;
	}












}
