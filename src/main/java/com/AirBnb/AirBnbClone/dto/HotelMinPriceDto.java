package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.Hotel;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HotelMinPriceDto {
    Hotel hotel;
    BigDecimal price;
}
