package com.rahul.services;

import com.rahul.dto.SeatDTO;
import com.rahul.entities.Seat;
import org.springframework.data.domain.Pageable;


import java.util.List;
import java.util.Map;

public interface SeatService {

    SeatDTO addSeat(Long screenId, Seat seat);

   Map<String, Object> getAllSeatsByFilter(Map<String, Object> filter, Pageable pageable, boolean paginate);

    SeatDTO getSeatById(Long seatId);

   SeatDTO getSeatsByScreenId(Long screenId);

    SeatDTO updateSeatById(Long seatId, Seat seat);

    SeatDTO deleteSeatById(Long seatId);

    List<SeatDTO> generateSeats(Long screenId);

    List<SeatDTO> getSeatsByShowId(Long showId);
}
