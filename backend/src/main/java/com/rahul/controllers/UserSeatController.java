package com.rahul.controllers;

import com.rahul.dto.SeatDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.response_wrapper.ResponseWrapper;
import com.rahul.services.SeatServiceImp;

import java.util.List;

@RestController
@RequestMapping("/api/v1/seats")
@CrossOrigin(origins = "http://localhost:5173")
public class UserSeatController {
	
	   @Autowired
	    private SeatService seatService;

       @Autowired
    UniversalResponse response;

//	    @GetMapping("/screen/{screenId}")
//	    public ResponseEntity<ResponseWrapper> getSeatsByScreenId(
//	            @PathVariable Long screenId
//	    ) {
//	        return seatService.getSeatsByScreenId(screenId);
//	    }


        @GetMapping("/screen/{screenId}")
        public ResponseEntity<ResponseWrapper> getSeatsByScreenId(
                @PathVariable Long screenId
        ) {
            SeatDTO seatDTO = seatService.getSeatsByScreenId(screenId);
            return response.send("Seat founded successfully", seatDTO, HttpStatus.OK);
        }


//	    @GetMapping("/show/{showId}")
//	    public ResponseEntity<ResponseWrapper> getSeatsByShowId(@PathVariable Long showId) {
//	        return seatService.getSeatsByShowId(showId);
//	    }


        @GetMapping("/show/{showId}")
        public ResponseEntity<ResponseWrapper> getSeatsByShowId(@PathVariable Long showId) {
            List<SeatDTO> seatDTOS = seatService.getSeatsByShowId(showId);
            return response.send("Seat founded successfully", seatDTOS, HttpStatus.OK);
        }
}
