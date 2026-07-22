package com.rahul.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingDTO {

    private Long bookingId;

    private Integer numberOfTickets;

    private Double totalAmount;

    private LocalDateTime bookingTime;

    private String bookingStatus;

    private LocalDateTime bookingDate;

    private String paymentStatus;
}
