package com.lab.hotel.repository;

import com.lab.hotel.model.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Chambre entity.
 * 
 * @author Soufiane Aboualam
 */
@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
}

