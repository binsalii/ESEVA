package com.akshaya.controller;

import com.akshaya.dto.BookingRequest;
import com.akshaya.entity.Booking;
import com.akshaya.entity.Centre;
import com.akshaya.entity.Service;
import com.akshaya.entity.User;
import com.akshaya.repository.BookingRepository;
import com.akshaya.repository.CentreRepository;
import com.akshaya.repository.ServiceRepository;
import com.akshaya.repository.UserRepository;
import com.akshaya.util.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = {"http://localhost:3000", "http://127.0.0.1:3000", "file://"})
public class BookingController {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ServiceRepository serviceRepository;
    
    @Autowired
    private CentreRepository centreRepository;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping
    public ResponseEntity<Booking> createBooking(@Valid @RequestBody BookingRequest bookingRequest,
                                                @RequestHeader("Authorization") String token) {
        try {
            // Extract user from token
            String email = jwtUtil.extractEmail(token.substring(7)); // Remove "Bearer " prefix
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Get service and centre
            Service service = serviceRepository.findById(bookingRequest.getServiceId())
                    .orElseThrow(() -> new RuntimeException("Service not found"));
            
            Centre centre = centreRepository.findById(bookingRequest.getCentreId())
                    .orElseThrow(() -> new RuntimeException("Centre not found"));
            
            // Check if slot is already booked
            List<Booking> existingBookings = bookingRepository.findByBookingDateAndTimeSlot(
                    bookingRequest.getBookingDate(), bookingRequest.getTimeSlot());
            if (!existingBookings.isEmpty()) {
                throw new RuntimeException("Time slot is already booked");
            }
            
            // Create booking
            Booking booking = new Booking();
            booking.setBookingId("AKSH" + System.currentTimeMillis());
            booking.setUser(user);
            booking.setService(service);
            booking.setCentre(centre);
            booking.setBookingDate(bookingRequest.getBookingDate());
            booking.setTimeSlot(bookingRequest.getTimeSlot());
            booking.setNotes(bookingRequest.getNotes());
            booking.setStatus(Booking.BookingStatus.PENDING);
            
            Booking savedBooking = bookingRepository.save(booking);
            return ResponseEntity.ok(savedBooking);
            
        } catch (Exception e) {
            throw new RuntimeException("Booking creation failed: " + e.getMessage());
        }
    }
    
    @GetMapping("/user")
    public ResponseEntity<List<Booking>> getUserBookings(@RequestHeader("Authorization") String token) {
        try {
            String email = jwtUtil.extractEmail(token.substring(7));
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            List<Booking> bookings = bookingRepository.findByUserOrderByCreatedAtDesc(user);
            return ResponseEntity.ok(bookings);
        } catch (Exception e) {
            throw new RuntimeException("Failed to fetch bookings: " + e.getMessage());
        }
    }
    
    @GetMapping("/available-slots")
    public ResponseEntity<List<String>> getAvailableSlots(@RequestParam LocalDate date) {
        // Return available time slots for a given date
        List<String> timeSlots = List.of(
            "09:00 AM", "09:30 AM", "10:00 AM", "10:30 AM",
            "11:00 AM", "11:30 AM", "02:00 PM", "02:30 PM",
            "03:00 PM", "03:30 PM", "04:00 PM", "04:30 PM"
        );
        
        // Filter out booked slots
        List<Booking> bookedSlots = bookingRepository.findByBookingDateAndTimeSlot(date, "");
        // Implementation to filter out booked slots would go here
        
        return ResponseEntity.ok(timeSlots);
    }
}




