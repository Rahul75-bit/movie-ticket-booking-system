package com.rahul.controllers;

import com.rahul.dto.ScreenDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.ScreenService;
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

import com.rahul.entities.Screen;
import com.rahul.response_wrapper.ResponseWrapper;
import com.rahul.services.ScreenServiceImp;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/screens")
@CrossOrigin(origins = "http://localhost:5173")
public class ScreenController {

	 @Autowired
	    private ScreenService screenService;

     @Autowired
    UniversalResponse response;

//	    @PostMapping("/theater/{theaterId}")
//	    public ResponseEntity<ResponseWrapper> addScreen(
//	            @RequestBody Screen screen,
//	            @PathVariable Long theaterId
//	    ) {
//	        return screenService.addScreen(screen, theaterId);
//	    }

        @PostMapping("/theater/{theaterId}")
        public ResponseEntity<ResponseWrapper> addScreen(
                @RequestBody Screen screen,
                @PathVariable Long theaterId
        ) {
            ScreenDTO screenDTO = screenService.addScreen(screen, theaterId);
            return response.send("Screen added successfully",screenDTO, HttpStatus.OK);
        }

//	    @GetMapping
//	    public ResponseEntity<ResponseWrapper> getAllScreens() {
//	        return screenService.getAllScreens();
//	    }



        @GetMapping
        public ResponseEntity<ResponseWrapper> getAllScreens() {
            List<ScreenDTO> screenDTOS = screenService.getAllScreens();
            return  response.send("Screen founded successfully", screenDTOS,HttpStatus.OK);
        }

//	    @GetMapping("/{id}")
//	    public ResponseEntity<ResponseWrapper> getScreenById(@PathVariable Long id) {
//	        return screenService.getScreenById(id);
//	    }

        @GetMapping("/{id}")
        public ResponseEntity<ResponseWrapper> getScreenById(@PathVariable Long id) {
            ScreenDTO screenDTO = screenService.getScreenById(id);
            return response.send("Screen founded successfully with id: " + id, screenDTO, HttpStatus.OK);
        }

//	    @GetMapping("/theater/{theaterId}")
//	    public ResponseEntity<ResponseWrapper> getScreensByTheaterId(@PathVariable Long theaterId) {
//	        return screenService.getScreensByTheaterId(theaterId);
//	    }


        @GetMapping("/theater/{theaterId}")
        public ResponseEntity<ResponseWrapper> getScreensByTheaterId(@PathVariable Long theaterId) {
            ScreenDTO screenDTO = screenService.getScreensByTheaterId(theaterId);
            return  response.send("Screen found successfully", screenDTO,HttpStatus.OK);
        }

//	    @PutMapping("/{id}")
//	    public ResponseEntity<ResponseWrapper> updateScreenById(
//	            @RequestBody Screen screen,
//	            @PathVariable Long id
//	    ) {
//	        return screenService.updateScreenById(screen, id);
//	    }


        @PutMapping("/{id}")
        public ResponseEntity<ResponseWrapper> updateScreenById(
                @RequestBody Screen screen,
                @PathVariable Long id
        ) {
            ScreenDTO screenDTO = screenService.updateScreenById(screen, id);
            return  response.send("Screen updated successfully", screenDTO,HttpStatus.OK);
        }


//	    @DeleteMapping("/{id}")
//	    public ResponseEntity<ResponseWrapper> deleteScreenById(@PathVariable Long id) {
//	        return screenService.deleteScreenById(id);
//	    }

        @DeleteMapping("/{id}")
        public ResponseEntity<ResponseWrapper> deleteScreenById(@PathVariable Long id) {
            ScreenDTO screenDTO = screenService.deleteScreenById(id);
            return  response.send("Screen deleted successfully", screenDTO,HttpStatus.OK);
        }

}
