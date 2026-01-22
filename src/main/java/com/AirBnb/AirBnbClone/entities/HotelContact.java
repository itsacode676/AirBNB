package com.AirBnb.AirBnbClone.entities;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HotelContact {
    private String email;
    private String phoneNumber;
    private String location; // Altitude & Longitude
    private String address;

}
