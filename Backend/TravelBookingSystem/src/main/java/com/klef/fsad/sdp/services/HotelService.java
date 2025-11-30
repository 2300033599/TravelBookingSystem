package com.klef.fsad.sdp.services;

import com.klef.fsad.sdp.model.Hotels;
import com.klef.fsad.sdp.repository.HotelsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    @Autowired
    private HotelsRepository hotelsRepository;

    // Add a new hotel
    public Hotels addHotel(Hotels hotel) {
        return hotelsRepository.save(hotel);
    }

    // Get all hotels
    public List<Hotels> getAllHotels() {
        return hotelsRepository.findAll();
    }

    // Get hotel by ID
    public Hotels getHotelById(Long id) {
        return hotelsRepository.findById(id).orElse(null);
    }

    // Get hotel by name
    public Hotels getHotelByName(String hotelName) {
        return hotelsRepository.findByHotelName(hotelName);
    }

    // Update hotel details
    public Hotels updateHotel(Long id, Hotels updatedHotel) {
        Hotels existingHotel = hotelsRepository.findById(id).orElse(null);
        if (existingHotel != null) {
            existingHotel.setLocation(updatedHotel.getLocation());
            existingHotel.setPricePerNight(updatedHotel.getPricePerNight());
            existingHotel.setStarRating(updatedHotel.getStarRating());
            existingHotel.setType(updatedHotel.getType());
            return hotelsRepository.save(existingHotel);
        }
        return null;
    }

    // Delete hotel
    public String deleteHotel(Long id) {
        if (hotelsRepository.existsById(id)) {
            hotelsRepository.deleteById(id);
            return "Hotel deleted successfully.";
        } else {
            return "Hotel not found.";
        }
    }
}
