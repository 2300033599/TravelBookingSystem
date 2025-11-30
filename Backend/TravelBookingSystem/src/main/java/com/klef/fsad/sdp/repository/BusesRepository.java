package com.klef.fsad.sdp.repository;

import com.klef.fsad.sdp.model.Buses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface BusesRepository extends JpaRepository<Buses, Long>
{
    Buses findByBusNumber(String busNumber);
}