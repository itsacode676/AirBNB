package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.Hotel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class HotelInfoDto {
    List<RoomDto> roomDto;
    HotelDto hotelDto;
}
