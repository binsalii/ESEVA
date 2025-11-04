package com.akshaya.repository;

import com.akshaya.entity.Booking;
import com.akshaya.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByUserOrderByCreatedAtDesc(User user);
    
    List<Booking> findByBookingDateAndTimeSlot(LocalDate bookingDate, String timeSlot);
    
    Optional<Booking> findByBookingId(String bookingId);
    
    List<Booking> findByUserAndStatus(User user, Booking.BookingStatus status);
}




