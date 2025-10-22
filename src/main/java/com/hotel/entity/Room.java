package com.hotel.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rooms")
public class Room {
    
    @Id
    @Column(name = "room_no")
    private String roomNo;
    
    @Column(name = "type", nullable = false)
    private String type;
    
    @Column(name = "price", nullable = false)
    private double price;
    
    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private RoomStatus status;
    
    // Default constructor
    public Room() {}
    
    // Constructor with parameters
    public Room(String roomNo, String type, double price, RoomStatus status) {
        this.roomNo = roomNo;
        this.type = type;
        this.price = price;
        this.status = status;
    }
    
    // Getters and Setters
    public String getRoomNo() {
        return roomNo;
    }
    
    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public RoomStatus getStatus() {
        return status;
    }
    
    public void setStatus(RoomStatus status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Room{" +
                "roomNo='" + roomNo + '\'' +
                ", type='" + type + '\'' +
                ", price=" + price +
                ", status=" + status +
                '}';
    }
}

