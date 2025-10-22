package com.hotel.repository;

import com.hotel.entity.Booking;
import com.hotel.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    List<Booking> findByStatus(BookingStatus status);
    
    List<Booking> findByRoomNo(String roomNo);
    
    List<Booking> findByCustomerName(String customerName);
    
    List<Booking> findByRoomNoAndStatus(String roomNo, BookingStatus status);
}

