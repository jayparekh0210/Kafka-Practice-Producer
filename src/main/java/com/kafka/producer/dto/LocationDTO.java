package com.kafka.producer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LocationDTO {

    private String riderId;
    private double longitude;
    private double latitude;

    @Override
    public String toString() {
        return "Location: {" +
                "riderId='" + riderId + '\'' +
                ", longitude=" + longitude +
                ", latitude=" + latitude +
                '}';
    }

}
