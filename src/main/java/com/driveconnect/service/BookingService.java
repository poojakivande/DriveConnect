
package com.driveconnect.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.driveconnect.entity.Booking;
import com.driveconnect.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking createBooking(Booking booking) {
        booking.setTotalAmount(booking.getHours() * booking.getHourlyRate());
        booking.setBookingStatus("PENDING");
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingsByUserId(String userId) {
        return bookingRepository.findByUserId(userId);
    }

    public List<Booking> getBookingsByDriverId(String driverId) {
        return bookingRepository.findByDriverId(driverId);
    }

    public Booking updateBookingStatus(String id, String status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setBookingStatus(status);
        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(String id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setBookingStatus("CANCELLED");
        return bookingRepository.save(booking);
    }
}
