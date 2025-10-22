package com.hotel.repository;

import com.hotel.entity.Room;
import com.hotel.entity.RoomStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, String> {
    
    List<Room> findByStatus(RoomStatus status);
    
    List<Room> findByType(String type);
    
    List<Room> findByStatusAndType(RoomStatus status, String type);
}

