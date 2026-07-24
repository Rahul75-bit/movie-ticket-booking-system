package com.rahul.controllers;

import com.rahul.dto.TheaterDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.response_wrapper.ResponseWrapper;


import java.util.List;

@RestController
@RequestMapping("/api/v1/theaters")
@CrossOrigin(origins = "http://localhost:5173")
public class UserTheaterController {
	
	   @Autowired
	    private TheaterService theaterService;

       @Autowired
       private UniversalResponse response;



//	    @GetMapping
//	    public ResponseEntity<ResponseWrapper> getAllTheatersForUser() {
//	        return theaterService.getAllTheatersForUser();
//	    }

        @GetMapping
        public ResponseEntity<ResponseWrapper> getAllTheatersForUser() {
            List<TheaterDTO> theaterDTOS  = theaterService.getAllTheatersForUser();
            return  response.send("Theater's are founded by user", theaterDTOS, HttpStatus.OK);
        }
//
//	    @GetMapping("/city/{city}")
//	    public ResponseEntity<ResponseWrapper> getTheatersByCity(@PathVariable String city) {
//	        return theaterService.getTheatersByCity(city);
//	    }


        @GetMapping("/city/{city}")
        public ResponseEntity<ResponseWrapper> getTheatersByCity(@PathVariable String city) {
            List<TheaterDTO> theaterDTOS =  theaterService.getTheatersByCity(city);
            return  response.send("Theater get by city name !!", theaterDTOS, HttpStatus.OK);
        }

}
