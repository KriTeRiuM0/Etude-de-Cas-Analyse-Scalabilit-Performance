package com.lab.hotel.service;

import com.lab.hotel.model.Chambre;
import com.lab.hotel.model.Client;
import com.lab.hotel.model.Reservation;
import com.lab.hotel.repository.ChambreRepository;
import com.lab.hotel.repository.ClientRepository;
import com.lab.hotel.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of the HotelService using JPA repositories.
 * 
 * @author Soufiane Aboualam
 */
@Service
@Transactional
public class HotelServiceImpl implements HotelService {

    private final ReservationRepository reservationRepository;
    private final ClientRepository clientRepository;
    private final ChambreRepository chambreRepository;

    public HotelServiceImpl(
            ReservationRepository reservationRepository,
            ClientRepository clientRepository,
            ChambreRepository chambreRepository) {
        this.reservationRepository = reservationRepository;
        this.clientRepository = clientRepository;
        this.chambreRepository = chambreRepository;
    }

    @Override
    public Reservation createReservation(Reservation reservation) {
        // Handle Client
        Client client = reservation.getClient();
        Optional<Client> existingClient = clientRepository.findByEmail(client.getEmail());
        if (existingClient.isPresent()) {
            reservation.setClient(existingClient.get());
        } else {
            clientRepository.save(client);
        }

        // Handle Chambre (Assume ID is passed or find available)
        // For simplicity/benchmark, we assume the chambre object has the ID set if it's
        // a specific room,
        // or we just save it as is if it's not managed strictly.
        // Ideally we should check if room exists.
        if (reservation.getChambre() != null && reservation.getChambre().getId() != null) {
            Chambre chambre = chambreRepository.findById(reservation.getChambre().getId())
                    .orElseThrow(() -> new RuntimeException("Chambre not found"));
            reservation.setChambre(chambre);
        } else if (reservation.getChambre() != null) {
            // Setup demo mode: if ID is null but type is provided, find first available
            // but for now let's just save the passed chambre if it's new (unlikely for a
            // real hotel but okay for benchmark data gen)
            // proper flow: JMeter sends a valid chambre ID.
            chambreRepository.save(reservation.getChambre());
        }

        return reservationRepository.save(reservation);
    }

    @Override
    public Optional<Reservation> getReservation(Long id) {
        return reservationRepository.findById(id);
    }

    @Override
    public Reservation updateReservation(Long id, Reservation incomingData) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        reservation.setDateDebut(incomingData.getDateDebut());
        reservation.setDateFin(incomingData.getDateFin());
        reservation.setPreferences(incomingData.getPreferences());

        // Update client info if provided (optional complexity)
        if (incomingData.getClient() != null) {
            // simpler to just update basic fields if they changed
            reservation.getClient().setTelephone(incomingData.getClient().getTelephone());
        }

        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
}
