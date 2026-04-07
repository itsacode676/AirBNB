package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.dto.BookingDto;
import com.AirBnb.AirBnbClone.dto.BookingRequest;
import com.AirBnb.AirBnbClone.dto.GuestDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface BookingService {
    BookingDto initBooking(BookingRequest bookingRequest);

    BookingDto addGuestsInBooking(Long bookingId ,
                                  List<GuestDto> guests);
}
