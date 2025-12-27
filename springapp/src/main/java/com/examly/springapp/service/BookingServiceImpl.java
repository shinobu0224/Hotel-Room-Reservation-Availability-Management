package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Booking;
import com.examly.springapp.repository.BookingRepo;

@Service
public class BookingServiceImpl implements BookingService {
    
    private final BookingRepo bookingRepo;
    public BookingServiceImpl(BookingRepo bookingRepo) {
        this.bookingRepo = bookingRepo;
    }

    @Override
    public Booking addBooking(Booking booking) {
        return bookingRepo.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    @Override
    public Booking getBookingById(int id) {
        return bookingRepo.findById(id).orElse(null);
    }

    @Override
    public Booking updateBooking(int id, Booking booking) {
        Booking existing = bookingRepo.findById(id).orElse(null);
        if(existing == null) {
            return null;
        }
        existing.setCheckInDate(booking.getCheckInDate());
        existing.setCheckOutDate(booking.getCheckOutDate());
        return bookingRepo.save(existing);
    }

    @Override
    public void deleteBooking(int id) {
        bookingRepo.deleteById(id);
    }
}
