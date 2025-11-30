package com.klef.fsad.sdp.services;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.sdp.model.Trains;
import com.klef.fsad.sdp.repository.TrainsRepository;

	@Service
	public class TrainService {

	    @Autowired
	    private TrainsRepository trainsRepository;

	    // Add a new train
	    public Trains addTrain(Trains train) {
	        return trainsRepository.save(train);
	    }

	    // Get all trains
	    public List<Trains> getAllTrains() {
	        return trainsRepository.findAll();
	    }

	    // Get a train by ID
	    public Trains getTrainById(Long id) {
	        Optional<Trains> trainOptional = trainsRepository.findById(id);
	        return trainOptional.orElse(null);  // Return null if train is not found
	    }

	    // Delete a train by ID
	    public String deleteTrain(Long id) {
	        Optional<Trains> trainOptional = trainsRepository.findById(id);
	        if (trainOptional.isPresent()) {
	            trainsRepository.deleteById(id);
	            return "Train deleted successfully";
	        } else {
	            return "Train not found";
	        }
	    }

	    // Update a train (if needed, this can be an additional method)
	    public Trains updateTrain(Long id, Trains trainDetails) {
	        Optional<Trains> trainOptional = trainsRepository.findById(id);
	        if (trainOptional.isPresent()) {
	            Trains existingTrain = trainOptional.get();
	            existingTrain.setTrainName(trainDetails.getTrainName());
	            existingTrain.setTrainNumber(trainDetails.getTrainNumber());
	            existingTrain.setSource(trainDetails.getSource());
	            existingTrain.setDestination(trainDetails.getDestination());
	            existingTrain.setDepartureTime(trainDetails.getDepartureTime());
	            existingTrain.setArrivalTime(trainDetails.getArrivalTime());
	            existingTrain.setPrice(trainDetails.getPrice());
	            existingTrain.setClassType(trainDetails.getClassType());
	            existingTrain.setTotalSeats(trainDetails.getTotalSeats());
	            existingTrain.setAvailableSeats(trainDetails.getAvailableSeats());
	            return trainsRepository.save(existingTrain);
	        } else {
	            return null;  // Train not found
	        }
	    }
	}
