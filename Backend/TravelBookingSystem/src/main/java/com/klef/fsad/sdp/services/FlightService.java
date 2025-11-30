package com.klef.fsad.sdp.services;

import com.klef.fsad.sdp.model.Flights;
import com.klef.fsad.sdp.repository.FlightsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class FlightService {

    @Autowired
    private FlightsRepository flightsRepository;

    // Add a new flight
    public Flights addFlight(Flights flight) {
        return flightsRepository.save(flight);
    }

    // Get all flights
    public List<Flights> getAllFlights() {
        return flightsRepository.findAll();
    }

    // Get flight by ID
    public Flights getFlightById(Long id) {
        Optional<Flights> flightOptional = flightsRepository.findById(id);
        return flightOptional.orElse(null);
    }

    // Update flight details
    public Flights updateFlight(Long id, Flights updatedFlight) {
        Optional<Flights> flightOptional = flightsRepository.findById(id);
        if (flightOptional.isPresent()) {
            Flights existingFlight = flightOptional.get();
            existingFlight.setAirline(updatedFlight.getAirline());
            existingFlight.setFlightNumber(updatedFlight.getFlightNumber());
            existingFlight.setSource(updatedFlight.getSource());
            existingFlight.setDestination(updatedFlight.getDestination());
            existingFlight.setDepartureTime(updatedFlight.getDepartureTime());
            existingFlight.setArrivalTime(updatedFlight.getArrivalTime());
            existingFlight.setPrice(updatedFlight.getPrice());
            return flightsRepository.save(existingFlight);
        }
        return null;
    }

    // Delete flight
    public String deleteFlight(Long id) {
        if (flightsRepository.existsById(id)) {
            flightsRepository.deleteById(id);
            return "Flight deleted successfully.";
        } else {
            return "Flight not found.";
        }
    }
    @Autowired
    private FlightsRepository flightsRepository1;

    public List<Flights> searchFlights(Map<String, String> filters) {
        String source = filters.get("source");
        String destination = filters.get("destination");
        String departureTime = filters.get("departureTime");
        String airline = filters.get("airline");
        String flightNumber = filters.get("flightNumber");
        double maxPrice = Double.parseDouble(filters.getOrDefault("maxPrice", "100000"));

        return flightsRepository.findByFilters(source, destination, departureTime, airline, flightNumber, maxPrice);
    }
    
}
