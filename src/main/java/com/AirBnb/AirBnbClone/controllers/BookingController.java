package com.AirBnb.AirBnbClone.controllers;

import com.AirBnb.AirBnbClone.dto.BookingDto;
import com.AirBnb.AirBnbClone.dto.BookingRequest;
import com.AirBnb.AirBnbClone.dto.GuestDto;
import com.AirBnb.AirBnbClone.services.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@RequiredArgsConstructor
public class BookingController {
    final private BookingService bookingService;
    @PostMapping
    ResponseEntity<BookingDto> initializeBooking(@RequestBody BookingRequest bookingRequest){
            return ResponseEntity.ok(bookingService.initBooking(bookingRequest));
    }

    @PostMapping("/{bookingId}/addGuests")
    ResponseEntity<BookingDto> addGuestsInBooking(@PathVariable Long bookingId ,
                                                  @RequestBody List<GuestDto> guests){
        return ResponseEntity.ok(bookingService.addGuestsInBooking(bookingId,guests));
    }
}
