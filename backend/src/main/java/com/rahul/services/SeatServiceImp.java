package com.rahul.services;


import java.util.*;


import com.rahul.dto.SeatDTO;
import com.rahul.globalExceptionHandling.CustomException;
import com.rahul.util.CustomQuerySpecification;
import org.modelmapper.ModelMapper;
import org.modelmapper.internal.util.CopyOnWriteLinkedHashMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;


import com.rahul.entities.MovieShow;
import com.rahul.entities.Screen;
import com.rahul.entities.Seat;
import com.rahul.repositories.BookingSeatRepository;
import com.rahul.repositories.MoviesShowRepository;
import com.rahul.repositories.ScreenRepository;
import com.rahul.repositories.SeatRepository;

import com.rahul.response_wrapper.UniversalResponse;

@Service
public class SeatServiceImp implements SeatService {

	   @Autowired
	    private SeatRepository seatRepository;

	    @Autowired
	    private ScreenRepository screenRepository;

	    @Autowired
	    private UniversalResponse response;
	    
	    @Autowired
	    private MoviesShowRepository moviesShowRepository;
	    
	    @Autowired
	    private BookingSeatRepository bookingSeatRepository;

        ModelMapper modelMapper = new ModelMapper();


        @Override
//	    public ResponseEntity<ResponseWrapper> addSeat(Long screenId, Seat seat) {
//
//	        Optional<Screen> screenOptional = screenRepository.findById(screenId);
//
//	        if (screenOptional.isEmpty()) {
//	            return response.send("Screen not found with id " + screenId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        seat.setScreen(screenOptional.get());
//
//	        if (seat.getIsBooked() == null) {
//	            seat.setIsBooked(false);
//	        }
//
//	        Seat savedSeat = seatRepository.save(seat);
//
//	        return response.send("Seat added successfully", savedSeat, HttpStatus.OK);
//	    }


        public SeatDTO addSeat(Long screenId, Seat seat) {

            SeatDTO seatDTO = new SeatDTO();
            Optional<Screen> screenOptional = screenRepository.findById(screenId);

            if (screenOptional.isEmpty()) {
               throw  new CustomException("Screen not found", HttpStatus.NOT_FOUND);
            }

            seat.setScreen(screenOptional.get());

            if (seat.getIsBooked() == null) {
                seat.setIsBooked(false);
            }

            Seat savedSeat = seatRepository.save(seat);

           seatDTO = modelMapper.map(savedSeat,SeatDTO.class);

           return  seatDTO;
        }

        @Override
//	    public ResponseEntity<ResponseWrapper> getAllSeats() {
//	        return response.send("Seats found successfully", seatRepository.findAll(), HttpStatus.OK);
//	    }


        public Map<String , Object> getAllSeatsByFilter(Map<String, Object> filter, Pageable pageable, boolean paginate) {

            Page<Seat> seatPage;
            List<Seat> seats;
            List<SeatDTO> seatDTOS = new ArrayList<>();
            long totalElements;

            CustomQuerySpecification<Seat> querySpecification = CustomQuerySpecification.getInstance(filter);

            if (paginate) {
                seatPage = seatRepository.findAll(querySpecification,pageable);
                seats = seatPage.getContent();
                totalElements = seatPage.getTotalElements();
            } else {
                seats = seatRepository.findAll(querySpecification);
                totalElements = seats.size();
            }
          List<Seat> seats1= seatRepository.findAll();

          if (!seats.isEmpty())
          {
              for (Seat seat:seats1)
              {
                  SeatDTO seatDTO =  modelMapper.map(seat, SeatDTO.class);
                  seatDTOS.add(seatDTO);
              }
          }
          else
          {
              throw  new CustomException("Screen not found", HttpStatus.NOT_FOUND);
          }

            Map<String, Object> map = new CopyOnWriteLinkedHashMap<>();
            map.put("seatDTOS", seatDTOS);
            map.put("total elements", totalElements);
            return map;

        }

        @Override
//	    public ResponseEntity<ResponseWrapper> getSeatById(Long seatId) {
//
//	        Optional<Seat> seatOptional = seatRepository.findById(seatId);
//
//	        if (seatOptional.isPresent()) {
//	            return response.send("Seat found successfully", seatOptional.get(), HttpStatus.OK);
//	        }
//
//	        return response.send("Seat not found with id " + seatId, null, HttpStatus.NOT_FOUND);
//	    }


        public SeatDTO getSeatById(Long seatId) {

            SeatDTO seatDTO;
            Optional<Seat> seatOptional = seatRepository.findById(seatId);

            if (seatOptional.isPresent()) {
              Seat seat=  seatOptional.get();
              seatDTO = modelMapper.map(seat,SeatDTO.class);
            }
            else
            {
              throw new CustomException("Seat not found with id " + seatId, HttpStatus.NOT_FOUND);
            }
            return seatDTO;


        }



        @Override
//	    public ResponseEntity<ResponseWrapper> getSeatsByScreenId(Long screenId) {
//	        return response.send(
//	                "Seats found successfully",
//	                seatRepository.findByScreenScreenId(screenId),
//	                HttpStatus.OK
//	        );
//	    }


        public SeatDTO getSeatsByScreenId(Long screenId)
        {
            SeatDTO seatDTO;
            Optional<Screen> screenOptional= screenRepository.findById(screenId);

              if (screenOptional.isPresent())
              {
                Screen screen=  screenOptional.get();
                seatDTO = modelMapper.map(screen, SeatDTO.class);
              }
              else {
                  throw  new CustomException("Screen is not present", HttpStatus.OK);
              }
              return seatDTO;
        }


        @Override
//	    public ResponseEntity<ResponseWrapper> updateSeatById(Long seatId, Seat seat) {
//
//	        Optional<Seat> seatOptional = seatRepository.findById(seatId);
//
//	        if (seatOptional.isEmpty()) {
//	            return response.send("Seat not found with id " + seatId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        Seat existingSeat = seatOptional.get();
//
//	        existingSeat.setSeatNumber(seat.getSeatNumber());
//	        existingSeat.setSeatType(seat.getSeatType());
//	        existingSeat.setIsBooked(seat.getIsBooked());
//
//	        Seat updatedSeat = seatRepository.save(existingSeat);
//
//	        return response.send("Seat updated successfully", updatedSeat, HttpStatus.OK);
//	    }


        public SeatDTO updateSeatById(Long seatId, Seat seat) {

            SeatDTO seatDTO;
            Optional<Seat> seatOptional = seatRepository.findById(seatId);

            if (seatOptional.isEmpty()) {
               throw new CustomException("Seat is not present", HttpStatus.NOT_FOUND);
            }

            Seat existingSeat = seatOptional.get();

            existingSeat.setSeatNumber(seat.getSeatNumber());
            existingSeat.setSeatType(seat.getSeatType());
            existingSeat.setIsBooked(seat.getIsBooked());

            Seat updatedSeat = seatRepository.save(existingSeat);

           seatDTO = modelMapper.map(updatedSeat, SeatDTO.class);

           return  seatDTO;
        }


        @Override
//	    public ResponseEntity<ResponseWrapper> deleteSeatById(Long seatId) {
//
//	        Optional<Seat> seatOptional = seatRepository.findById(seatId);
//
//	        if (seatOptional.isPresent()) {
//	            Seat seat = seatOptional.get();
//	            seatRepository.deleteById(seatId);
//
//	            return response.send("Seat deleted successfully", seat, HttpStatus.OK);
//	        }
//
//	        return response.send("Seat not found with id " + seatId, null, HttpStatus.NOT_FOUND);
//	    }


        public SeatDTO deleteSeatById(Long seatId) {

            SeatDTO seatDTO;
            Optional<Seat> seatOptional = seatRepository.findById(seatId);

            if (seatOptional.isPresent()) {
                Seat seat = seatOptional.get();
                seatRepository.deleteById(seatId);

              seatDTO = modelMapper.map(seat, SeatDTO.class);
            }
            else
            {
                throw new CustomException("Seat is not present", HttpStatus.NOT_FOUND);
            }

            return  seatDTO;


        }


        @Override
//	    public ResponseEntity<ResponseWrapper> getSeatsByShowId(Long showId) {
//
//	        MovieShow show = moviesShowRepository.findById(showId).orElse(null);
//
//	        if (show == null) {
//	            return response.send("Show not found", null, HttpStatus.NOT_FOUND);
//	        }
//
//	        Long screenId = show.getScreen().getScreenId();
//
//	        List<Seat> seats = seatRepository.findByScreenScreenId(screenId);
//
//	        List<SeatResponseDto> seatResponse = seats.stream().map(seat -> {
//
//	        	boolean booked = bookingSeatRepository
//	        	        .existsBySeatSeatIdAndBookingMovieShowShowIdAndBookingBookingStatus(
//	        	                seat.getSeatId(),
//	        	                showId,
//	        	                "CONFIRMED"
//	        	        );
//
//	            return new SeatResponseDto(
//	                    seat.getSeatId(),
//	                    seat.getSeatNumber(),
//	                    seat.getSeatType(),
//	                    booked
//	            );
//	        }).toList();
//
//	        return response.send("Seats found successfully", seatResponse, HttpStatus.OK);
//	    }



        public List<SeatDTO> getSeatsByShowId(Long showId) {

           List<SeatDTO> seatDTOS = new ArrayList<>();
            Optional<MovieShow> showOptional = moviesShowRepository.findById(showId);

            if (showOptional.isPresent()) {

                MovieShow show = showOptional.get();

                Long screenId = show.getScreen().getScreenId();

                List<Seat> seats = seatRepository.findByScreenScreenId(screenId);

                for (Seat seat : seats) {
                    SeatDTO seatDTO = modelMapper.map(seat, SeatDTO.class);
                    seatDTOS.add(seatDTO);
                }

            } else {
                throw new CustomException("Show is not present", HttpStatus.NOT_FOUND);
            }

            return seatDTOS;
        }

            @Override
//	    public ResponseEntity<ResponseWrapper> generateSeats(Long screenId) {
//
//	        Optional<Screen> screenOptional = screenRepository.findById(screenId);
//
//	        if (screenOptional.isEmpty()) {
//	            return response.send("Screen not found with id " + screenId, null, HttpStatus.NOT_FOUND);
//	        }
//
//	        Screen screen = screenOptional.get();
//
//	        String[] rows = {"A", "B", "C", "D", "E"};
//
//	        for (String row : rows) {
//	            for (int i = 1; i <= 10; i++) {
//
//	                String seatNumber = row + i;
//
//	                boolean exists = seatRepository
//	                        .existsByScreenScreenIdAndSeatNumber(screenId, seatNumber);
//
//	                if (exists) {
//	                    continue;
//	                }
//
//	                Seat seat = new Seat();
//	                seat.setSeatNumber(seatNumber);
//
//	                if (row.equals("A") || row.equals("B")) {
//	                    seat.setSeatType("REGULAR");
//	                } else if (row.equals("C") || row.equals("D")) {
//	                    seat.setSeatType("PREMIUM");
//	                } else {
//	                    seat.setSeatType("VIP");
//	                }
//
//	                seat.setIsBooked(false);
//	                seat.setScreen(screen);
//
//	                seatRepository.save(seat);
//	            }
//	        }
//
//	        return response.send("50 seats generated successfully", null, HttpStatus.OK);
//	    }



        public List<SeatDTO> generateSeats(Long screenId) {

            Screen screen = screenRepository.findById(screenId)
                    .orElseThrow(() ->
                            new CustomException("Screen is not present", HttpStatus.NOT_FOUND));

            List<SeatDTO> seatDTOList = new ArrayList<>();

            String[] rows = {"A", "B", "C", "D", "E"};

            for (String row : rows) {
                for (int i = 1; i <= 10; i++) {

                    String seatNumber = row + i;

                    boolean exists = seatRepository
                            .existsByScreenScreenIdAndSeatNumber(screenId, seatNumber);

                    if (exists) {
                        continue;
                    }

                    Seat seat = new Seat();
                    seat.setSeatNumber(seatNumber);

                    if (row.equals("A") || row.equals("B")) {
                        seat.setSeatType("REGULAR");
                    } else if (row.equals("C") || row.equals("D")) {
                        seat.setSeatType("PREMIUM");
                    } else {
                        seat.setSeatType("VIP");
                    }

                    seat.setIsBooked(false);
                    seat.setScreen(screen);

                    Seat savedSeat = seatRepository.save(seat);

                    seatDTOList.add(modelMapper.map(savedSeat, SeatDTO.class));
                }
            }

            return seatDTOList;
        }


}
