package com.rahul.services;

import com.rahul.dto.TheaterDTO;
import com.rahul.entities.Theater;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface TheaterService {

    TheaterDTO addTheater(Theater theater);

    List<TheaterDTO> getAllTheaters();

    TheaterDTO getTheaterById(Long id);

    TheaterDTO updateTheaterById(Theater theater, Long id);

    TheaterDTO deleteTheaterById(Long id);


    List<TheaterDTO> getAllTheatersForUser();

    List<TheaterDTO> getTheatersByCity(String city);
}
