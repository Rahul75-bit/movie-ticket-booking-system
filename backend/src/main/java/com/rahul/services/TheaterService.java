package com.rahul.services;

import com.rahul.entities.Theater;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

public interface TheaterService {
    ResponseEntity<ResponseWrapper> addTheater(Theater theater);

    ResponseEntity<ResponseWrapper> getAllTheaters();

    ResponseEntity<ResponseWrapper> getTheaterById(Long id);

    ResponseEntity<ResponseWrapper> updateTheaterById(Theater theater, Long id);

    ResponseEntity<ResponseWrapper> deleteTheaterById(Long id);


    ResponseEntity<ResponseWrapper> getAllTheatersForUser();

    ResponseEntity<ResponseWrapper> getTheatersByCity(String city);
}
