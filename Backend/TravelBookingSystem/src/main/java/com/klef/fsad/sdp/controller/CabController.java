package com.klef.fsad.sdp.controller;

import com.klef.fsad.sdp.model.Cabs;
import com.klef.fsad.sdp.services.CabService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cabs")
@CrossOrigin(origins = "*")  // Enable CORS if frontend is accessing this API
public class CabController {

    @Autowired
    private CabService cabService;

    // Add a new cab
    @PostMapping("/add")
    public Cabs addCab(@RequestBody Cabs cab) {
        return cabService.addCab(cab);
    }

    // Get all cabs
    @GetMapping("/all")
    public List<Cabs> getAllCabs() {
        return cabService.getAllCabs();
    }

    // Get a cab by ID
    @GetMapping("/{id}")
    public Cabs getCabById(@PathVariable Long id) {
        return cabService.getCabById(id);
    }

    // Update cab details
    @PutMapping("/update/{id}")
    public Cabs updateCab(@PathVariable Long id, @RequestBody Cabs cab) {
        return cabService.updateCab(id, cab);
    }

    // Delete a cab by ID
    @DeleteMapping("/delete/{id}")
    public String deleteCab(@PathVariable Long id) {
        return cabService.deleteCab(id);
    }
}
