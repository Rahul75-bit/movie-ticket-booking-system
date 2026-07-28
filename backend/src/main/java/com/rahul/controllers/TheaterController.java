package com.rahul.controllers;

import com.rahul.dto.TheaterDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rahul.entities.Theater;
import com.rahul.response_wrapper.ResponseWrapper;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/theaters")
@CrossOrigin(origins = "http://localhost:5173")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;

    @Autowired
    private UniversalResponse response;

//	    @PostMapping
//	    public ResponseEntity<ResponseWrapper> addTheater(@RequestBody Theater theater) {
//	        return theaterService.addTheater(theater);
//	    }

    @PostMapping
    public ResponseEntity<ResponseWrapper> addTheater(@RequestBody Theater theater) {
        TheaterDTO theaterDTO = theaterService.addTheater(theater);
        return response.send("Theater added", theaterDTO, HttpStatus.OK);

    }

//	    @GetMapping
//	    public ResponseEntity<ResponseWrapper> getAllTheaters() {
//	        return theaterService.getAllTheaters();
//	    }

    @PostMapping("/getAllTheatersByFilter")
    public ResponseEntity<ResponseWrapper> getAllTheatersByFilter(
            @RequestBody Map<String, Object> filter, Pageable pageable, @RequestParam(defaultValue = "true") boolean paginate) {
        Map<String, Object> theaterDTOS = theaterService.getAllTheatersByFilter(filter, pageable, paginate);
        return response.send("Theates founded successfully!", theaterDTOS, HttpStatus.OK);
    }

//	    @GetMapping("/{id}")
//	    public ResponseEntity<ResponseWrapper> getTheaterById(@PathVariable Long id) {
//	        return theaterService.getTheaterById(id);
//	    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseWrapper> getTheaterById(@PathVariable Long id) {
        TheaterDTO theaterDTO = theaterService.getTheaterById(id);
        return response.send("Theater founded !!", theaterDTO, HttpStatus.OK);
    }
//
//	    @PutMapping("/{id}")
//	    public ResponseEntity<ResponseWrapper> updateTheaterById(
//	            @RequestBody Theater theater,
//	            @PathVariable Long id
//	    ) {
//	        return theaterService.updateTheaterById(theater, id);
//	    }


    @PutMapping("/{id}")
    public ResponseEntity<ResponseWrapper> updateTheaterById(
            @RequestBody Theater theater,
            @PathVariable Long id
    ) {
        TheaterDTO theaterDTO = theaterService.updateTheaterById(theater, id);
        return response.send("Theater is updated successfully !!", theaterDTO, HttpStatus.OK);

    }

//	    @DeleteMapping("/{id}")
//	    public ResponseEntity<ResponseWrapper> deleteTheaterById(@PathVariable Long id) {
//	        return theaterService.deleteTheaterById(id);
//	    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseWrapper> deleteTheaterById(@PathVariable Long id) {
        TheaterDTO theaterDTO = theaterService.deleteTheaterById(id);
        return response.send("Theater is deleted successfully !!", theaterDTO, HttpStatus.OK);
    }


}
