package com.klef.fsad.sdp.repository;

import com.klef.fsad.sdp.model.Flights;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightsRepository extends JpaRepository<Flights, Long> {
    Flights findByFlightNumber(String flightNumber);
    @Query("SELECT f FROM Flights f WHERE " +
            "(:source IS NULL OR f.source = :source) AND " +
            "(:destination IS NULL OR f.destination = :destination) AND " +
            "(:departureTime IS NULL OR f.departureTime = :departureTime) AND " +
            "(:airline IS NULL OR f.airline = :airline) AND " +
            "(:flightNumber IS NULL OR f.flightNumber = :flightNumber) AND " +
            "(:maxPrice IS NULL OR f.price <= :maxPrice)")
     List<Flights> findByFilters(
         @Param("source") String source,
         @Param("destination") String destination,
         @Param("departureTime") String departureTime,
         @Param("airline") String airline,
         @Param("flightNumber") String flightNumber,
         @Param("maxPrice") Double maxPrice
     );
}
