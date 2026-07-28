package com.rahul.services;

import com.rahul.dto.TheaterDTO;
import com.rahul.entities.Theater;
import org.springframework.data.domain.Pageable;


import java.util.List;
import java.util.Map;

public interface TheaterService {

    TheaterDTO addTheater(Theater theater);

    Map<String, Object> getAllTheatersByFilter(Map<String, Object> filter, Pageable pageable, boolean paginate);

    TheaterDTO getTheaterById(Long id);

    TheaterDTO updateTheaterById(Theater theater, Long id);

    TheaterDTO deleteTheaterById(Long id);


    List<TheaterDTO> getAllTheatersForUser();

    List<TheaterDTO> getTheatersByCity(String city);
}
