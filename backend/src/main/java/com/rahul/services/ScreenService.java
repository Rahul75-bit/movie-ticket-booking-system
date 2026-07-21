package com.rahul.services;

import com.rahul.entities.Screen;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

public interface ScreenService {
    ResponseEntity<ResponseWrapper> addScreen(Screen screen, Long theaterId);

    ResponseEntity<ResponseWrapper> getAllScreens();

    ResponseEntity<ResponseWrapper> getScreenById(Long id);

    ResponseEntity<ResponseWrapper> getScreensByTheaterId(Long theaterId);

    ResponseEntity<ResponseWrapper> updateScreenById(Screen screen, Long id);

    ResponseEntity<ResponseWrapper> deleteScreenById(Long id);
}
