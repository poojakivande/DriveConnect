
package com.driveconnect.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.driveconnect.entity.Booking;
import com.driveconnect.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUserId(@PathVariable String userId) {
        return bookingService.getBookingsByUserId(userId);
    }

    @GetMapping("/driver/{driverId}")
    public List<Booking> getBookingsByDriverId(@PathVariable String driverId) {
        return bookingService.getBookingsByDriverId(driverId);
    }

    @PutMapping("/{id}/accept")
    public Booking acceptBooking(@PathVariable String id) {
        return bookingService.updateBookingStatus(id, "CONFIRMED");
    }

    @PutMapping("/{id}/reject")
    public Booking rejectBooking(@PathVariable String id) {
        return bookingService.updateBookingStatus(id, "REJECTED");
    }

    @PutMapping("/{id}/cancel")
    public Booking cancelBooking(@PathVariable String id) {
        return bookingService.cancelBooking(id);
    }
}
