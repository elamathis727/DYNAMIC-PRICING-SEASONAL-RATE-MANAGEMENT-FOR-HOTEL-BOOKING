package com.examly.springapp.service;

import java.util.Optional;

import com.examly.springapp.model.Booking;

public interface BookingService {

    Booking createBooking(Booking booking);

    Optional<Booking> getBookingById(Long bookingId);
}
