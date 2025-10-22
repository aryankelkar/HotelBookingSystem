package com.hotel.service;

import com.hotel.entity.Room;
import com.hotel.entity.RoomStatus;
import com.hotel.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {
    
    @Autowired
    private RoomRepository roomRepository;
    
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }
    
    public List<Room> getAvailableRooms() {
        return roomRepository.findByStatus(RoomStatus.AVAILABLE);
    }
    
    public List<Room> getRoomsByType(String type) {
        return roomRepository.findByType(type);
    }
    
    public List<Room> getAvailableRoomsByType(String type) {
        return roomRepository.findByStatusAndType(RoomStatus.AVAILABLE, type);
    }
    
    public Optional<Room> getRoomByRoomNo(String roomNo) {
        return roomRepository.findById(roomNo);
    }
    
    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }
    
    public void updateRoomStatus(String roomNo, RoomStatus status) {
        Optional<Room> roomOpt = roomRepository.findById(roomNo);
        if (roomOpt.isPresent()) {
            Room room = roomOpt.get();
            room.setStatus(status);
            roomRepository.save(room);
        }
    }
    
    public boolean isRoomAvailable(String roomNo) {
        Optional<Room> roomOpt = roomRepository.findById(roomNo);
        return roomOpt.isPresent() && roomOpt.get().getStatus() == RoomStatus.AVAILABLE;
    }
    
    public void deleteRoom(String roomNo) {
        roomRepository.deleteById(roomNo);
    }
}

