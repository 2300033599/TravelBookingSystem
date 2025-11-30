package com.klef.fsad.sdp.controller;

import com.klef.fsad.sdp.model.Hotels;
import com.klef.fsad.sdp.services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
@CrossOrigin(origins = "*") // You can restrict this in production
public class HotelController {

    @Autowired
    private HotelService hotelService;

    // Create a new hotel
    @PostMapping("/add")
    public Hotels addHotel(@RequestBody Hotels hotel) {
        return hotelService.addHotel(hotel);
    }

    // Get all hotels
    @GetMapping("/all")
    public List<Hotels> getAllHotels() {
        return hotelService.getAllHotels();
    }

    // Get a hotel by ID
    @GetMapping("/{id}")
    public Hotels getHotelById(@PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    // Get a hotel by name
    @GetMapping("/name/{hotelName}")
    public Hotels getHotelByName(@PathVariable String hotelName) {
        return hotelService.getHotelByName(hotelName);
    }

    // Update a hotel by ID
    @PutMapping("/update/{id}")
    public Hotels updateHotel(@PathVariable Long id, @RequestBody Hotels updatedHotel) {
        return hotelService.updateHotel(id, updatedHotel);
    }

    // Delete a hotel by ID
    @DeleteMapping("/delete/{id}")
    public String deleteHotel(@PathVariable Long id) {
        return hotelService.deleteHotel(id);
    }
}
