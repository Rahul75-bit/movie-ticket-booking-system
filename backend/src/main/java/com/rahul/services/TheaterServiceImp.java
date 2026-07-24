package com.rahul.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.rahul.dto.BookingDTO;
import com.rahul.dto.TheaterDTO;
import com.rahul.entities.Booking;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.rahul.entities.Theater;
import com.rahul.repositories.TheaterRepository;
import com.rahul.response_wrapper.ResponseWrapper;
import com.rahul.response_wrapper.UniversalResponse;

@Service
public class TheaterServiceImp implements TheaterService{

	  @Autowired
	    private TheaterRepository theaterRepository;

	    @Autowired
	    private UniversalResponse response;

        ModelMapper modelMapper = new ModelMapper();

//        @Override
//	    public ResponseEntity<ResponseWrapper> addTheater(Theater theater) {
//	        Theater savedTheater = theaterRepository.save(theater);
//	        return response.send("Theater saved successfully", savedTheater, HttpStatus.OK);
//	    }

    @Override
    public TheaterDTO addTheater(Theater theater) {
        Theater savedTheater = theaterRepository.save(theater);

        TheaterDTO theaterDTO =modelMapper.map(savedTheater, TheaterDTO.class);

        return theaterDTO;
    }

//        @Override
//	    public ResponseEntity<ResponseWrapper> getAllTheaters() {
//	        return response.send("Theaters found successfully", theaterRepository.findAll(), HttpStatus.OK);
//	    }

        @Override
        public List<TheaterDTO> getAllTheaters()
        {

            List<Theater> addedTheaters = theaterRepository.findAll();

            List<TheaterDTO> theaterDTOS= new ArrayList<>();

            for (Theater theater : addedTheaters)
            {
                TheaterDTO theaterDTO =modelMapper.map(theater,TheaterDTO.class);

                theaterDTOS.add(theaterDTO);
            }

                return theaterDTOS;
        }

//    @Override
//	    public ResponseEntity<ResponseWrapper> getTheaterById(Long id) {
//	        Optional<Theater> existingTheater = theaterRepository.findById(id);
//
//	        if (existingTheater.isPresent()) {
//	            return response.send("Theater found successfully", existingTheater.get(), HttpStatus.OK);
//	        }
//
//	        return response.send("Theater not found with id " + id, null, HttpStatus.NOT_FOUND);
//	    }

        @Override
        public TheaterDTO getTheaterById(Long id)
        {

            TheaterDTO theaterDTO = new TheaterDTO();
            Optional<Theater> existingTheater = theaterRepository.findById(id);

            if (existingTheater.isPresent())
            {

                Theater theater = existingTheater.get();
                theaterDTO = modelMapper.map(theater,TheaterDTO.class);
            }
                return theaterDTO;
        }


//        @Override
//	    public ResponseEntity<ResponseWrapper> updateTheaterById(Theater theater, Long id) {
//	        Optional<Theater> existingTheater = theaterRepository.findById(id);
//
//	        if (existingTheater.isPresent()) {
//	            Theater updatedTheater = existingTheater.get();
//
//	            updatedTheater.setName(theater.getName());
//	            updatedTheater.setAddress(theater.getAddress());
//	            updatedTheater.setTheaterImgUrl(theater.getTheaterImgUrl());
//
//	            Theater savedTheater = theaterRepository.save(updatedTheater);
//
//	            return response.send("Theater updated successfully", savedTheater, HttpStatus.OK);
//	        }
//
//	        return response.send("Theater not found with id " + id, null, HttpStatus.NOT_FOUND);
//	    }

        @Override
        public TheaterDTO updateTheaterById(Theater theater, Long id)
        {

            TheaterDTO theaterDTO = new TheaterDTO();
            Optional<Theater> existingTheater = theaterRepository.findById(id);

            if (existingTheater.isPresent())
            {
                Theater updatedTheater = existingTheater.get();

                updatedTheater.setName(theater.getName());
                updatedTheater.setAddress(theater.getAddress());
                updatedTheater.setTheaterImgUrl(theater.getTheaterImgUrl());

                Theater savedTheater = theaterRepository.save(updatedTheater);

                theaterDTO=modelMapper.map(savedTheater,TheaterDTO.class);

            }
                return theaterDTO;


        }

//        @Override
//	    public ResponseEntity<ResponseWrapper> deleteTheaterById(Long id) {
//	        Optional<Theater> existingTheater = theaterRepository.findById(id);
//
//	        if (existingTheater.isPresent()) {
//	            Theater theater = existingTheater.get();
//	            theaterRepository.deleteById(id);
//
//	            return response.send("Theater deleted successfully", theater, HttpStatus.OK);
//	        }
//
//	        return response.send("Theater not found with id " + id, null, HttpStatus.NOT_FOUND);
//	    }

        @Override
        public TheaterDTO deleteTheaterById(Long id)
        {
            TheaterDTO theaterDTO = new TheaterDTO();
            Optional<Theater> existingTheater = theaterRepository.findById(id);

            if (existingTheater.isPresent())
            {
                Theater theater = existingTheater.get();
                theaterRepository.deleteById(id);

                theaterDTO = modelMapper.map(theater, TheaterDTO.class);
            }
                return theaterDTO;
        }



//        @Override
//	    public ResponseEntity<ResponseWrapper> getAllTheatersForUser() {
//	        return response.send(
//	                "Theaters found successfully",
//	                theaterRepository.findAll(),
//	                HttpStatus.OK
//	        );
//	    }

        @Override
        public List<TheaterDTO> getAllTheatersForUser()
        {
           List<Theater> existingTheatersByUser=  theaterRepository.findAll();

           List<TheaterDTO> theaterDTOS = new ArrayList<>();
           if(!existingTheatersByUser.isEmpty()) {
               for (Theater theater : existingTheatersByUser) {
                   TheaterDTO theaterDTO = modelMapper.map(theater, TheaterDTO.class);

                   theaterDTOS.add(theaterDTO);
               }
           }
           return theaterDTOS;
        }


//    @Override
//	    public ResponseEntity<ResponseWrapper> getTheatersByCity(String city) {
//	        return response.send(
//	                "Theaters found successfully",
//	                theaterRepository.findByCityIgnoreCase(city),
//	                HttpStatus.OK
//	        );
//	    }

        @Override
        public List<TheaterDTO> getTheatersByCity(String city)
        {

             List<TheaterDTO> theaterDTOS = new ArrayList<>();

             List<Theater> existingTheaters =theaterRepository.findByCityIgnoreCase(city);

             for (Theater theater : existingTheaters)
             {
                 TheaterDTO theaterDTO = modelMapper.map(theater, TheaterDTO.class);

                 theaterDTOS.add(theaterDTO);
             }
                 return  theaterDTOS;

        }
}
