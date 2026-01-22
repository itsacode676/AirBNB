package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.HotelContact;
import lombok.*;


@NoArgsConstructor
@Getter
@Setter
public class HotelDto{
    private Long id;
    private String city;
    private String[] photos;
    private String[] amenities;
    private Boolean active;
    private HotelContact hotelContact;

}
