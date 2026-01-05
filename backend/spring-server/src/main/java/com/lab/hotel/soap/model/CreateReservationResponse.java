package com.lab.hotel.soap.model;

/**
 * @author Soufiane Aboualam
 */

import jakarta.xml.bind.annotation.*;
import lombok.Data;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"reservation"})
@XmlRootElement(name = "createReservationResponse", namespace = "http://benchmark.com/hotel/soap")
@Data
public class CreateReservationResponse {
    @XmlElement(namespace = "http://benchmark.com/hotel/soap", required = true)
    protected ReservationInfo reservation;
}

