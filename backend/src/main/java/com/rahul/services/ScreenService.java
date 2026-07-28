package com.rahul.services;

import com.rahul.dto.ScreenDTO;
import com.rahul.entities.Screen;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

public interface ScreenService {
    ScreenDTO addScreen(Screen screen, Long theaterId);

    Map<String, Object> getAllScreensByFilter(Map<String, Object> filter, Pageable pageable, boolean paginate);

    ScreenDTO getScreenById(Long id);

    ScreenDTO getScreensByTheaterId(Long theaterId);

   ScreenDTO updateScreenById(Screen screen, Long id);

    ScreenDTO deleteScreenById(Long id);
}
