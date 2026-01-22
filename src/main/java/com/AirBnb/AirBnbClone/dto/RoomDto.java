package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.Hotel;
import lombok.Getter;
import lombok.Setter;


import java.math.BigDecimal;

@Getter
@Setter
public class RoomDto{
    private Long id;
    private Hotel hotelId;
    private BigDecimal basePrice;
    private String type;
    private String[] photos;
    private String[] amenities;

    private Integer totalCount;
    private Integer capacity;

}
