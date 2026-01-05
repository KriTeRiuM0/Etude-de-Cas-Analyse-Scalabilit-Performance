package com.lab.hotel.service;

import com.lab.hotel.model.Reservation;
import java.util.List;
import java.util.Optional;

/**
 * Core business logic interface.
 * 
 * @author Soufiane Aboualam
 */
public interface HotelService {
    Reservation createReservation(Reservation reservation);
    Optional<Reservation> getReservation(Long id);
    Reservation updateReservation(Long id, Reservation incomingData);
    void deleteReservation(Long id);
    List<Reservation> getAllReservations();
}

