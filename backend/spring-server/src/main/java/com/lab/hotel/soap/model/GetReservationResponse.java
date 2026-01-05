package com.lab.hotel.soap.model;

/**
 * @author Soufiane Aboualam
 */

import jakarta.xml.bind.annotation.*;
import lombok.Data;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"reservation"})
@XmlRootElement(name = "getReservationResponse", namespace = "http://benchmark.com/hotel/soap")
@Data
public class GetReservationResponse {
    @XmlElement(namespace = "http://benchmark.com/hotel/soap", required = true)
    protected ReservationInfo reservation;
}

