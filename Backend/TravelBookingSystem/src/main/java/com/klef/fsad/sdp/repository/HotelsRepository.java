package com.klef.fsad.sdp.repository;

import com.klef.fsad.sdp.model.Hotels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HotelsRepository extends JpaRepository<Hotels, Long> 
{
    Hotels findByHotelName(String name);
}