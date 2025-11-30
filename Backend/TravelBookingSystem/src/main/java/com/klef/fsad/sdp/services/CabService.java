package com.klef.fsad.sdp.services;

import com.klef.fsad.sdp.model.Cabs;
import com.klef.fsad.sdp.repository.CabsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CabService {

    @Autowired
    private CabsRepository cabsRepository;

    // Add a new cab
    public Cabs addCab(Cabs cab) {
        return cabsRepository.save(cab);
    }

    // Get all cabs
    public List<Cabs> getAllCabs() {
        return cabsRepository.findAll();
    }

    // Get cab by ID
    public Cabs getCabById(Long id) {
        return cabsRepository.findById(id).orElse(null);
    }

    // Update cab details
    public Cabs updateCab(Long id, Cabs updatedCab) {
        Cabs existingCab = cabsRepository.findById(id).orElse(null);
        if (existingCab != null) {
            existingCab.setProvider(updatedCab.getProvider());
            existingCab.setCabType(updatedCab.getCabType());
            existingCab.setPrice(updatedCab.getPrice());
            existingCab.setLocation(updatedCab.getLocation());
            return cabsRepository.save(existingCab);
        }
        return null;
    }

    // Delete cab
    public String deleteCab(Long id) {
        if (cabsRepository.existsById(id)) {
            cabsRepository.deleteById(id);
            return "Cab deleted successfully.";
        } else {
            return "Cab not found.";
        }
    }
}
