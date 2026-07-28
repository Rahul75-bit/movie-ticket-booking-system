package com.rahul.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.rahul.entities.MovieShow;

@Repository
public interface MoviesShowRepository extends JpaRepository<MovieShow, Long>, JpaSpecificationExecutor<MovieShow> {
	
	List<MovieShow> findByMovieMovieId(Long movieId);
	List<MovieShow> findByScreenTheaterTheaterId(Long theaterId);
}
