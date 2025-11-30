package com.klef.fsad.sdp.controller;

import com.klef.fsad.sdp.model.Flights;
import com.klef.fsad.sdp.services.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "http://localhost:2489/")  // Enable CORS if frontend is accessing this API
public class FlightController {

    @Autowired
    private FlightService flightsService;

    // Add a new flight
    @PostMapping("/add")
    public Flights addFlight(@RequestBody Flights flight) {
        return flightsService.addFlight(flight);
    }

    // Get all flights
    @GetMapping("/all")
    public List<Flights> getAllFlights() {
        return flightsService.getAllFlights();
    }

    // Get a single flight by ID
    @GetMapping("/{id}")
    public Flights getFlightById(@PathVariable Long id) {
        return flightsService.getFlightById(id);
    }

    // Update a flight by ID
    @PutMapping("/update/{id}")
    public Flights updateFlight(@PathVariable Long id, @RequestBody Flights flight) {
        return flightsService.updateFlight(id, flight);
    }

    // Delete a flight by ID
    @DeleteMapping("/delete/{id}")
    public String deleteFlight(@PathVariable Long id) {
        return flightsService.deleteFlight(id);
    }
    @Autowired
    private FlightService flightService;

    @PostMapping("/search")
    public ResponseEntity<List<Flights>> searchFlights(@RequestBody Map<String, String> filters) {
        List<Flights> results = flightService.searchFlights(filters);
        return ResponseEntity.ok(results);
    }
}
