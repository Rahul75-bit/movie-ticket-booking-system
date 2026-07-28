package com.rahul.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.rahul.dto.MovieDTO;
import com.rahul.dto.ScreenDTO;
import com.rahul.entities.Movie;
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

import com.rahul.entities.Screen;
import com.rahul.entities.Theater;
import com.rahul.repositories.ScreenRepository;
import com.rahul.repositories.TheaterRepository;
import com.rahul.response_wrapper.UniversalResponse;

@Service
public class ScreenServiceImp implements ScreenService {

	   @Autowired
	    private ScreenRepository screenRepository;

	    @Autowired
	    private TheaterRepository theaterRepository;

	    @Autowired
	    private UniversalResponse response;

        ModelMapper modelMapper = new ModelMapper();

        @Override
//	    public ResponseEntity<ResponseWrapper> addScreen(Screen screen, Long theaterId) {
//	        Optional<Theater> theaterOptional = theaterRepository.findById(theaterId);
//
//	        if (theaterOptional.isEmpty()) {
//	            return response.send("Theater not found with id " + theaterId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        screen.setTheater(theaterOptional.get());
//
//	        Screen savedScreen = screenRepository.save(screen);
//
//	        return response.send("Screen saved successfully", savedScreen, HttpStatus.OK);
//	    }


        public ScreenDTO addScreen(Screen screen, Long theaterId) {
            ScreenDTO screenDTO = new ScreenDTO();
            Optional<Theater> theaterOptional = theaterRepository.findById(theaterId);

            if (theaterOptional.isEmpty()) {
               throw  new CustomException("Theater is not found with id: " + theaterId, HttpStatus.NOT_FOUND);
            }

            screen.setTheater(theaterOptional.get());

            Screen savedScreen = screenRepository.save(screen);

            screenDTO = modelMapper.map(savedScreen, ScreenDTO.class);

            return screenDTO;
        }

        @Override
//	    public ResponseEntity<ResponseWrapper> getAllScreens() {
//	        return response.send("Screens found successfully", screenRepository.findAll(), HttpStatus.OK);
//	    }


        public Map<String, Object> getAllScreensByFilter(Map<String, Object> filter, Pageable pageable, boolean paginate)
        {
            Page<Screen> screenPage;
            List<Screen> screens;
            List<ScreenDTO> screenDTOS = new ArrayList<>();
            long totalElements;

            CustomQuerySpecification<Screen> querySpecification= CustomQuerySpecification.getInstance(filter);

            if (paginate)
            {
               screenPage = screenRepository.findAll(querySpecification, pageable);
               screens = screenPage.getContent();
               totalElements = screenPage.getTotalElements();
            }
            else {
               screens = screenRepository.findAll(querySpecification);
               totalElements = screens.size();
            }

            List<Screen> theaters = screenRepository.findAll();
            if (!theaters.isEmpty())
            {
                for (Screen screen:theaters)
                {
                    ScreenDTO screenDTO = modelMapper.map(screen,ScreenDTO.class);

                    screenDTOS.add(screenDTO);
                }
            }
            else {
                throw new CustomException("Please add screens", HttpStatus.NOT_FOUND);
            }

          Map<String, Object> map = new CopyOnWriteLinkedHashMap<>();
                  map.put("screenDTOS", screenDTOS);
                          map.put("totalElements", totalElements);
                          return map;



        }

    @Override
//	    public ResponseEntity<ResponseWrapper> getScreensByTheaterId(Long theaterId) {
//	        return response.send(
//	                "Screens found successfully",
//	                screenRepository.findByTheaterTheaterId(theaterId),
//	                HttpStatus.OK
//	        );
//	    }


        public ScreenDTO getScreensByTheaterId(Long theaterId) {

            ScreenDTO screenDTO = new ScreenDTO();
              Optional<Screen> screen =  screenRepository.findById(theaterId);
              if (screen.isPresent())
              {
                Screen screen1=  screen.get();
                screenDTO = modelMapper.map(screen1, ScreenDTO.class);
              }
              else
              {
                  throw new CustomException("Please add theater", HttpStatus.NOT_FOUND);
              }
              return screenDTO;
        }

        @Override
//	    public ResponseEntity<ResponseWrapper> getScreenById(Long id) {
//	        Optional<Screen> existingScreen = screenRepository.findById(id);
//
//	        if (existingScreen.isPresent()) {
//	            return response.send("Screen found successfully", existingScreen.get(), HttpStatus.OK);
//	        }
//
//	        return response.send("Screen not found with id " + id, null, HttpStatus.NOT_FOUND);
//	    }


        public ScreenDTO getScreenById(Long id) {

            ScreenDTO screenDTO = new ScreenDTO();
            Optional<Screen> existingScreen = screenRepository.findById(id);

            if (existingScreen.isPresent()) {
               Screen screen= existingScreen.get();
                screenDTO = modelMapper.map(screen, ScreenDTO.class);

            }
            else {
                throw new CustomException("Please add screens", HttpStatus.NOT_FOUND);
            }
             return  screenDTO;




        }

        @Override
//	    public ResponseEntity<ResponseWrapper> updateScreenById(Screen screen, Long id) {
//	        Optional<Screen> existingScreen = screenRepository.findById(id);
//
//	        if (existingScreen.isPresent()) {
//	            Screen updatedScreen = existingScreen.get();
//
//	            updatedScreen.setScreenNo(screen.getScreenNo());
//	            updatedScreen.setTotalSeats(screen.getTotalSeats());
//
//	            Screen savedScreen = screenRepository.save(updatedScreen);
//
//	            return response.send("Screen updated successfully", savedScreen, HttpStatus.OK);
//	        }
//
//	        return response.send("Screen not found with id " + id, null, HttpStatus.NOT_FOUND);
//	    }


        public ScreenDTO updateScreenById(Screen screen, Long id) {

            ScreenDTO screenDTO;
            Screen updatedScreen = screenRepository.findById(id)
                    .orElseThrow(() -> new CustomException("Please add screens", HttpStatus.NOT_FOUND));

                updatedScreen.setScreenNo(screen.getScreenNo());
                updatedScreen.setTotalSeats(screen.getTotalSeats());

                Screen savedScreen = screenRepository.save(updatedScreen);
                screenDTO = modelMapper.map(savedScreen, ScreenDTO.class);

            return  screenDTO;
        }

        @Override
//	    public ResponseEntity<ResponseWrapper> deleteScreenById(Long id) {
//	        Optional<Screen> existingScreen = screenRepository.findById(id);
//
//	        if (existingScreen.isPresent()) {
//	            Screen screen = existingScreen.get();
//	            screenRepository.deleteById(id);
//
//	            return response.send("Screen deleted successfully", screen, HttpStatus.OK);
//	        }
//
//	        return response.send("Screen not found with id " + id, null, HttpStatus.NOT_FOUND);
//	    }

        public ScreenDTO deleteScreenById(Long id) {

            Screen screen = screenRepository.findById(id)
                    .orElseThrow(() -> new CustomException(
                            "Screen not found",
                            HttpStatus.NOT_FOUND));

            ScreenDTO screenDTO = modelMapper.map(screen, ScreenDTO.class);
            screenRepository.delete(screen);

            return screenDTO;
        }

}
