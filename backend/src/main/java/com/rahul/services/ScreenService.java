package com.rahul.services;

import com.rahul.dto.ScreenDTO;
import com.rahul.entities.Screen;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ScreenService {
    ScreenDTO addScreen(Screen screen, Long theaterId);

     List<ScreenDTO> getAllScreens();

    ScreenDTO getScreenById(Long id);

    ScreenDTO getScreensByTheaterId(Long theaterId);

   ScreenDTO updateScreenById(Screen screen, Long id);

    ScreenDTO deleteScreenById(Long id);
}
