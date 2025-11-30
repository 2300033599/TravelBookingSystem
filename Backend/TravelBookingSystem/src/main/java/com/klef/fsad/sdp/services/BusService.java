package com.klef.fsad.sdp.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.sdp.model.Buses;
import com.klef.fsad.sdp.repository.BusesRepository;
@Service
public class BusService {
		    @Autowired
	    private BusesRepository busesRepository;

	    // Add a new bus
	    public Buses addBus(Buses bus) {
	        return busesRepository.save(bus);
	    }

	    // Get all buses
	    public List<Buses> getAllBuses() {
	        return busesRepository.findAll();
	    }

	    // Get a single bus by ID
	    public Buses getBusById(Long id) {
	        Optional<Buses> busOptional = busesRepository.findById(id);
	        return busOptional.orElse(null);
	    }

	    // Update a bus
	    public Buses updateBus(Long id, Buses updatedBus) {
	        Optional<Buses> optionalBus = busesRepository.findById(id);
	        if (optionalBus.isPresent()) {
	            Buses existingBus = optionalBus.get();
	          	existingBus.setBusNumber(updatedBus.getBusNumber());
	            existingBus.setSource(updatedBus.getSource());
	            existingBus.setDestination(updatedBus.getDestination());
	            existingBus.setDepartureTime(updatedBus.getDepartureTime());
	            existingBus.setArrivalTime(updatedBus.getArrivalTime());
	            existingBus.setPrice(updatedBus.getPrice());
	            existingBus.setTotalSeats(updatedBus.getTotalSeats());
	            existingBus.setAvailableSeats(updatedBus.getAvailableSeats());
	            return busesRepository.save(existingBus);
	        }
	        return null;
	    }

	    // Delete a bus by ID
	    public String deleteBus(Long id) {
	        if (busesRepository.existsById(id)) {
	            busesRepository.deleteById(id);
	            return "Bus deleted successfully";
	        } else {
	            return "Bus not found";
	        }
	    }
	}

