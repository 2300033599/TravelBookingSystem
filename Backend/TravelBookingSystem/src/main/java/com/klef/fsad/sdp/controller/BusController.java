package com.klef.fsad.sdp.controller;

import com.klef.fsad.sdp.model.Buses;
import com.klef.fsad.sdp.services.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buses")
@CrossOrigin(origins = "*") // Enable CORS for frontend access
public class BusController {

    @Autowired
    private BusService busService;

    // Add a new bus
    @PostMapping("/add")
    public Buses addBus(@RequestBody Buses bus) {
        return busService.addBus(bus);
    }

    // Get all buses
    @GetMapping("/all")
    public List<Buses> getAllBuses() {
        return busService.getAllBuses();
    }

    // Get bus by ID
    @GetMapping("/{id}")
    public Buses getBusById(@PathVariable Long id) {
        return busService.getBusById(id);
    }

    // Update bus details
    @PutMapping("/update/{id}")
    public Buses updateBus(@PathVariable Long id, @RequestBody Buses updatedBus) {
        return busService.updateBus(id, updatedBus);
    }

    // Delete a bus by ID
    @DeleteMapping("/delete/{id}")
    public String deleteBus(@PathVariable Long id) {
        return busService.deleteBus(id);
    }
}
