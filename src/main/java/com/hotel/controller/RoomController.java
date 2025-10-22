package com.hotel.controller;

import com.hotel.entity.Room;
import com.hotel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/rooms")
public class RoomController {
    
    @Autowired
    private RoomService roomService;
    
    @GetMapping("/available")
    public String showAvailableRooms(Model model) {
        List<Room> availableRooms = roomService.getAvailableRooms();
        model.addAttribute("rooms", availableRooms);
        model.addAttribute("title", "Available Rooms");
        return "available_rooms";
    }
    
    @GetMapping("/all")
    public String showAllRooms(Model model) {
        List<Room> allRooms = roomService.getAllRooms();
        model.addAttribute("rooms", allRooms);
        model.addAttribute("title", "All Rooms");
        return "available_rooms";
    }
    
    @GetMapping("/filter")
    public String filterRoomsByType(@RequestParam String type, Model model) {
        List<Room> rooms = roomService.getAvailableRoomsByType(type);
        model.addAttribute("rooms", rooms);
        model.addAttribute("title", "Available " + type + " Rooms");
        return "available_rooms";
    }
}

