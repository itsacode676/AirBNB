package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.dto.HotelDto;

public interface HotelService {
    HotelDto createHotel(HotelDto hotel);
    HotelDto getHotelById(Long id);

    HotelDto updateHotel(HotelDto hotel);

    void deleteHotelById(Long id);

    String activateHotel(Long id);
}
