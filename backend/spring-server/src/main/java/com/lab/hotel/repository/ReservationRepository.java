package com.lab.hotel.repository;

import com.lab.hotel.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Reservation entity.
 * 
 * @author Soufiane Aboualam
 */
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}

