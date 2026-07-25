package com.rahul.services;

import com.rahul.dto.SeatDTO;
import com.rahul.entities.Seat;
import com.rahul.response_wrapper.ResponseWrapper;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface SeatService {

    SeatDTO addSeat(Long screenId, Seat seat);

    List<SeatDTO> getAllSeats();

    SeatDTO getSeatById(Long seatId);

   SeatDTO getSeatsByScreenId(Long screenId);

    SeatDTO updateSeatById(Long seatId, Seat seat);

    SeatDTO deleteSeatById(Long seatId);

    List<SeatDTO> generateSeats(Long screenId);

    List<SeatDTO> getSeatsByShowId(Long showId);
}
