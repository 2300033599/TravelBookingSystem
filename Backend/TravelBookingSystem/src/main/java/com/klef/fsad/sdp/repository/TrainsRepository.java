package com.klef.fsad.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.fsad.sdp.model.Trains;
@Repository
public interface TrainsRepository extends JpaRepository<Trains, Long> {
    Trains findByTrainNumber(String trainNumber);
}