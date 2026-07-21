package com.rahul.services;

import com.rahul.entities.Seat;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

public interface SeatService {
    ResponseEntity<ResponseWrapper> addSeat(Long screenId, Seat seat);

    ResponseEntity<ResponseWrapper> getAllSeats();

    ResponseEntity<ResponseWrapper> getSeatById(Long seatId);

    ResponseEntity<ResponseWrapper> getSeatsByScreenId(Long screenId);

    ResponseEntity<ResponseWrapper> updateSeatById(Long seatId, Seat seat);

    ResponseEntity<ResponseWrapper> deleteSeatById(Long seatId);

    ResponseEntity<ResponseWrapper> generateSeats(Long screenId);

    ResponseEntity<ResponseWrapper> getSeatsByShowId(Long showId);
}
