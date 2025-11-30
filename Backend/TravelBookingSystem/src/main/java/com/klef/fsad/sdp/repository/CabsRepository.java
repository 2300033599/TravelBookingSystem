package com.klef.fsad.sdp.repository;

import com.klef.fsad.sdp.model.Cabs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface CabsRepository extends JpaRepository<Cabs, Long> 
{
    Cabs findByCabNumber(String cabNumber);
}