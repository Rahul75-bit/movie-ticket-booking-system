package com.rahul.controllers;

import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Map;

import com.rahul.dto.BookingDTO;
import com.rahul.response_wrapper.UniversalResponse;
import com.rahul.services.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rahul.response_wrapper.ResponseWrapper;

@RestController
@RequestMapping("/api/v1/bookings")
@CrossOrigin(origins = "http://localhost:5173")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UniversalResponse response;

//	    @PostMapping("/user/{userId}/show/{showId}")
//	    public ResponseEntity<ResponseWrapper> createBooking(
//	            @PathVariable Long userId,
//	            @PathVariable Long showId,
//	            @RequestBody List<Long> seatIds
//	    ) {
//	        return bookingService.createBooking(userId, showId, seatIds);
//	    }

    @PostMapping("/user/{userId}/show/{showId}")
    public ResponseEntity<ResponseWrapper> createBooking(
            @PathVariable Long userId,
            @PathVariable Long showId,
            @RequestBody List<Long> seatIds
    ) {
        BookingDTO bookingDTO = bookingService.createBooking(userId, showId, seatIds);
        return response.send("booking confirmed successfully", bookingDTO, HttpStatus.OK);
    }

//    @GetMapping
//    public ResponseEntity<ResponseWrapper> getAllBookings() {
//
//        List<BookingDTO> bookingDTOS = bookingService.getAllBookings();
//
//        return response.send("Bookings founded successfully", bookingDTOS, HttpStatus.OK);
//    }

    @PostMapping("/getAllBookingsByFilter")
    public ResponseEntity<ResponseWrapper> getAllBookingsByFilter
            (@RequestBody Map<String, Object> filter, Pageable pageable , @RequestParam(defaultValue = "true") boolean paginate) {

        Map<String, Object> bookingDTOS = bookingService.getAllBookingsByFilter(filter,pageable, paginate);

        return response.send("Bookings founded successfully", bookingDTOS, HttpStatus.OK);
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<ResponseWrapper> getBookingById(@PathVariable Long bookingId) {

        BookingDTO bookingDTO = bookingService.getBookingById(bookingId);

        return response.send("Bookings found successfully", bookingDTO, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ResponseWrapper> getBookingsByUserId(@PathVariable Long userId) {

        List<BookingDTO> bookingDTOS = bookingService.getBookingsByUserId(userId);

        return response.send("Bookings are founded successfully", bookingDTOS, HttpStatus.OK);
    }

    @PutMapping("/cancel/{bookingId}")
    public ResponseEntity<ResponseWrapper> cancelBooking(@PathVariable Long bookingId) {
        BookingDTO bookingDTOS = bookingService.cancelBooking(bookingId);
        return response.send("cancelled bookings are founded", bookingDTOS, HttpStatus.OK);
    }

    // Cancelled booking ko My Bookings se permanently hide karne ke liye
//	    @PutMapping("/hide/{bookingId}")
//	    public ResponseEntity<ResponseWrapper> hideBooking(@PathVariable Long bookingId) {
//            BookingDTO bookingDTO = bookingService.hideBooking(bookingId);
//            return  response.send("cancelled bookings are founded",bookingDTO, HttpStatus.OK);
//	    }

    @PutMapping("/hide/{bookingId}")
    public ResponseEntity<ResponseWrapper> hideBooking(@PathVariable Long bookingId) {
        BookingDTO bookingDTO = bookingService.hideBooking(bookingId);
        return response.send("cancelled bookings are founded", bookingDTO, HttpStatus.OK);
    }

}
