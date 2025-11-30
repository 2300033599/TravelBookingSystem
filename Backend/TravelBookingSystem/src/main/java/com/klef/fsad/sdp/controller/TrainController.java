package com.klef.fsad.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.sdp.model.Trains;
import com.klef.fsad.sdp.services.TrainService;

@RestController
@RequestMapping("/api/trains")
public class TrainController {
	@Autowired
    private TrainService trainService;

    @PostMapping("/add")
    public Trains addTrain(@RequestBody Trains train) {
        return trainService.addTrain(train);
    }

    @GetMapping("/all")
    public List<Trains> getAllTrains() {
        return trainService.getAllTrains();
    }

    @GetMapping("/{id}")
    public Trains getTrainById(@PathVariable Long id) {
        return trainService.getTrainById(id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTrain(@PathVariable Long id) {
        return trainService.deleteTrain(id);
    }
}
