package com.rahul.controllers;

import com.rahul.dto.SeatDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.entities.Seat;
import com.rahul.response_wrapper.ResponseWrapper;
import com.rahul.services.SeatServiceImp;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/seats")
@CrossOrigin(origins = "http://localhost:5173")
public class SeatController {
	
	 @Autowired
	    private SeatService seatService;

     @Autowired
    UniversalResponse response;

//	    @PostMapping("/screen/{screenId}")
//	    public ResponseEntity<ResponseWrapper> addSeat(
//	            @PathVariable Long screenId,
//	            @RequestBody Seat seat
//	    ) {
//	        return seatService.addSeat(screenId, seat);
//	    }


    @PostMapping("/screen/{screenId}")
    public ResponseEntity<ResponseWrapper> addSeat(
            @PathVariable Long screenId,
            @RequestBody Seat seat
    ) {
        SeatDTO seatDTO = seatService.addSeat(screenId, seat);
        return response.send("Seat added successfully", seatDTO, HttpStatus.OK);
    }

//	    @GetMapping
//	    public ResponseEntity<ResponseWrapper> getAllSeats() {
//	        return seatService.getAllSeats();
//	    }


        @GetMapping
        public ResponseEntity<ResponseWrapper> getAllSeats() {
            List<SeatDTO> seatDTOS = seatService.getAllSeats();
            return response.send("Seat founded successfully", seatDTOS, HttpStatus.OK);
        }
//      @GetMapping("/{seatId}")
//	    public ResponseEntity<ResponseWrapper> getSeatById(@PathVariable Long seatId) {
//	        return seatService.getSeatById(seatId);
//	    }


        @GetMapping("/{seatId}")
        public ResponseEntity<ResponseWrapper> getSeatById(@PathVariable Long seatId) {
            SeatDTO seatDTO = seatService.getSeatById(seatId);
            return response.send("Seat founded successfully", seatDTO, HttpStatus.OK);
        }


//	    @GetMapping("/screen/{screenId}")
//	    public ResponseEntity<ResponseWrapper> getSeatsByScreenId(@PathVariable Long screenId) {
//	        return seatService.getSeatsByScreenId(screenId);
//	    }


        @GetMapping("/screen/{screenId}")
        public ResponseEntity<ResponseWrapper> getSeatsByScreenId(@PathVariable Long screenId) {
            SeatDTO seatDTO= seatService.getSeatsByScreenId(screenId);
            return response.send("Seat founded successfully", seatDTO, HttpStatus.OK);
        }

//        @GetMapping("/screen/{showId}")
//        public ResponseEntity<ResponseWrapper> getSeatsByShowId(@PathVariable Long showId) {
//            return seatService.getSeatsByShowId(showId);
//        }

        @GetMapping("/screen/{showId}")
        public ResponseEntity<ResponseWrapper> getSeatsByShowId(@PathVariable Long showId) {
            List<SeatDTO> seatDTOS = seatService.getSeatsByShowId(showId);
            return response.send("Seat founded successfully", seatDTOS, HttpStatus.OK);
        }


//        @PutMapping("/{seatId}")
//	    public ResponseEntity<ResponseWrapper> updateSeatById(
//	            @PathVariable Long seatId,
//	            @RequestBody Seat seat
//	    ) {
//	        return seatService.updateSeatById(seatId, seat);
//	    }


        @PutMapping("/{seatId}")
        public ResponseEntity<ResponseWrapper> updateSeatById(
                @PathVariable Long seatId,
                @RequestBody Seat seat
        ) {
            SeatDTO seatDTO = seatService.updateSeatById(seatId, seat);
            return response.send("Seat updated successfully", seatDTO, HttpStatus.OK);
        }

//	    @DeleteMapping("/{seatId}")
//	    public ResponseEntity<ResponseWrapper> deleteSeatById(@PathVariable Long seatId) {
//	        return seatService.deleteSeatById(seatId);
//	    }


        @DeleteMapping("/{seatId}")
        public ResponseEntity<ResponseWrapper> deleteSeatById(@PathVariable Long seatId) {
            SeatDTO seatDTO = seatService.deleteSeatById(seatId);
            return response.send("Seat deleted successfully", seatDTO, HttpStatus.OK);
        }


//	    @PostMapping("/generate/{screenId}")
//	    public ResponseEntity<ResponseWrapper> generateSeats(@PathVariable Long screenId) {
//	        return seatService.generateSeats(screenId);
//	    }

        @PostMapping("/generate/{screenId}")
        public ResponseEntity<ResponseWrapper> generateSeats(@PathVariable Long screenId) {
            List<SeatDTO> seatDTOS = seatService.generateSeats(screenId);
            return response.send("Seat deleted successfully", seatDTOS, HttpStatus.OK);
        }

}
