package com.hotel.controller;

import com.hotel.entity.Booking;
import com.hotel.entity.Room;
import com.hotel.service.BookingService;
import com.hotel.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/bookings")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private RoomService roomService;
    
    @GetMapping("/form")
    public String showBookingForm(Model model) {
        List<Room> availableRooms = roomService.getAvailableRooms();
        model.addAttribute("availableRooms", availableRooms);
        model.addAttribute("booking", new Booking());
        model.addAttribute("title", "Book a Room");
        
        // Convert rooms to JSON for JavaScript pricing calculator
        try {
            String roomsJson = new com.fasterxml.jackson.databind.ObjectMapper()
                .writeValueAsString(availableRooms);
            model.addAttribute("roomsJson", roomsJson);
        } catch (Exception e) {
            model.addAttribute("roomsJson", "[]");
        }
        
        return "book_room";
    }
    
    @PostMapping("/create")
    public String createBooking(@ModelAttribute Booking booking, RedirectAttributes redirectAttributes) {
        try {
            Booking savedBooking = bookingService.createBooking(booking);
            redirectAttributes.addFlashAttribute("success", 
                "Booking created successfully! Booking ID: " + savedBooking.getBookingId());
            return "redirect:/bookings/all";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/bookings/form";
        }
    }
    
    @GetMapping("/all")
    public String showAllBookings(Model model) {
        List<Booking> bookings = bookingService.getAllBookings();
        
        // Add room pricing information for each booking
        for (Booking booking : bookings) {
            try {
                java.util.Optional<Room> roomOptional = roomService.getRoomByRoomNo(booking.getRoomNo());
                if (roomOptional.isPresent()) {
                    Room room = roomOptional.get();
                    // Calculate total cost for this booking
                    double totalCost = booking.calculateTotalCost(room.getPrice());
                    booking.setTotalCost(totalCost);
                    booking.setRoomPrice(room.getPrice());
                    booking.setRoomType(room.getType());
                } else {
                    // If room not found, set default values
                    booking.setTotalCost(0.0);
                    booking.setRoomPrice(0.0);
                    booking.setRoomType("Unknown");
                }
            } catch (Exception e) {
                // If room not found, set default values
                booking.setTotalCost(0.0);
                booking.setRoomPrice(0.0);
                booking.setRoomType("Unknown");
            }
        }
        
        model.addAttribute("bookings", bookings);
        model.addAttribute("title", "All Bookings");
        return "bookings";
    }
    
    @GetMapping("/checkin")
    public String showCheckInForm(Model model) {
        List<Booking> bookedRooms = bookingService.getBookingsByStatus(com.hotel.entity.BookingStatus.BOOKED);
        model.addAttribute("bookings", bookedRooms);
        model.addAttribute("title", "Check-In");
        return "checkin";
    }
    
    @PostMapping("/checkin/{bookingId}")
    public String checkIn(@PathVariable Long bookingId, RedirectAttributes redirectAttributes) {
        try {
            bookingService.checkIn(bookingId);
            redirectAttributes.addFlashAttribute("success", "Check-in successful!");
            return "redirect:/bookings/all";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/bookings/checkin";
        }
    }
    
    @GetMapping("/checkout")
    public String showCheckOutForm(Model model) {
        List<Booking> checkedInRooms = bookingService.getBookingsByStatus(com.hotel.entity.BookingStatus.CHECKED_IN);
        model.addAttribute("bookings", checkedInRooms);
        model.addAttribute("title", "Check-Out");
        return "checkout";
    }
    
    @PostMapping("/checkout/{bookingId}")
    public String checkOut(@PathVariable Long bookingId, RedirectAttributes redirectAttributes) {
        try {
            bookingService.checkOut(bookingId);
            redirectAttributes.addFlashAttribute("success", "Check-out successful!");
            return "redirect:/bookings/all";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/bookings/checkout";
        }
    }
}

