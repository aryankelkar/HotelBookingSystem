package com.hotel.service;

import com.hotel.entity.Booking;
import com.hotel.entity.BookingStatus;
import com.hotel.entity.RoomStatus;
import com.hotel.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private RoomService roomService;
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findByStatus(status);
    }
    
    public List<Booking> getBookingsByRoom(String roomNo) {
        return bookingRepository.findByRoomNo(roomNo);
    }
    
    public List<Booking> getBookingsByCustomer(String customerName) {
        return bookingRepository.findByCustomerName(customerName);
    }
    
    public Optional<Booking> getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId);
    }
    
    public Booking createBooking(Booking booking) {
        // Check if room is available
        if (!roomService.isRoomAvailable(booking.getRoomNo())) {
            throw new RuntimeException("Room " + booking.getRoomNo() + " is not available");
        }
        
        // Set booking date to current date if not provided
        if (booking.getBookingDate() == null) {
            booking.setBookingDate(LocalDate.now());
        }
        
        // Set status to BOOKED if not provided
        if (booking.getStatus() == null) {
            booking.setStatus(BookingStatus.BOOKED);
        }
        
        Booking savedBooking = bookingRepository.save(booking);
        
        // Update room status to OCCUPIED
        roomService.updateRoomStatus(booking.getRoomNo(), RoomStatus.OCCUPIED);
        
        return savedBooking;
    }
    
    public Booking checkIn(Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            if (booking.getStatus() == BookingStatus.BOOKED) {
                booking.setStatus(BookingStatus.CHECKED_IN);
                booking.setCheckInDate(LocalDate.now());
                return bookingRepository.save(booking);
            } else {
                throw new RuntimeException("Booking must be in BOOKED status to check in");
            }
        } else {
            throw new RuntimeException("Booking not found with ID: " + bookingId);
        }
    }
    
    public Booking checkOut(Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            if (booking.getStatus() == BookingStatus.CHECKED_IN) {
                booking.setStatus(BookingStatus.CHECKED_OUT);
                booking.setCheckOutDate(LocalDate.now());
                Booking savedBooking = bookingRepository.save(booking);
                
                // Update room status back to AVAILABLE
                roomService.updateRoomStatus(booking.getRoomNo(), RoomStatus.AVAILABLE);
                
                return savedBooking;
            } else {
                throw new RuntimeException("Booking must be in CHECKED_IN status to check out");
            }
        } else {
            throw new RuntimeException("Booking not found with ID: " + bookingId);
        }
    }
    
    public void cancelBooking(Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isPresent()) {
            Booking booking = bookingOpt.get();
            if (booking.getStatus() == BookingStatus.BOOKED) {
                booking.setStatus(BookingStatus.CANCELLED);
                bookingRepository.save(booking);
                
                // Update room status back to AVAILABLE
                roomService.updateRoomStatus(booking.getRoomNo(), RoomStatus.AVAILABLE);
            } else {
                throw new RuntimeException("Only BOOKED bookings can be cancelled");
            }
        } else {
            throw new RuntimeException("Booking not found with ID: " + bookingId);
        }
    }
    
    public void deleteBooking(Long bookingId) {
        bookingRepository.deleteById(bookingId);
    }
}

