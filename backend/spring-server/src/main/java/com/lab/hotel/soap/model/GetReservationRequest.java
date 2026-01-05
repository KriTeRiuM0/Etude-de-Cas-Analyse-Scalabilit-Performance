package com.lab.hotel.soap.model;

/**
 * @author Soufiane Aboualam
 */

import jakarta.xml.bind.annotation.*;
import lombok.Data;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {"id"})
@XmlRootElement(name = "getReservationRequest", namespace = "http://benchmark.com/hotel/soap")
@Data
public class GetReservationRequest {
    @XmlElement(namespace = "http://benchmark.com/hotel/soap")
    protected long id;
}

