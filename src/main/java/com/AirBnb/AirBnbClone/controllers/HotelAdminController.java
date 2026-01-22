package com.AirBnb.AirBnbClone.controllers;


import com.AirBnb.AirBnbClone.dto.HotelDto;
import com.AirBnb.AirBnbClone.services.HotelService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin/hotels")
@RestController
@RequiredArgsConstructor
@Slf4j
public class HotelAdminController {
    private final HotelService hotelService;

    @PostMapping
    ResponseEntity<HotelDto> createHotel(@RequestBody HotelDto hotel){
        log.info("Attempted to create a hotel with id : "+ hotel.getId());
        HotelDto newHotel = hotelService.createHotel(hotel);
        return  new ResponseEntity<>(newHotel, HttpStatus.CREATED);
    }

    @GetMapping("/{hoteId}")
    ResponseEntity<HotelDto> getHotelForId (@PathVariable Long hoteId){
        log.info("Attempted to get a hotel with id : "+ hoteId);
        HotelDto newHotel = hotelService.getHotelById(hoteId);
        return  new ResponseEntity<>(newHotel, HttpStatus.FOUND);
    }

    @PutMapping
    ResponseEntity<HotelDto> updateHotel (@RequestBody HotelDto hotel){
        log.info("Attempted to update a hotel with id : "+ hotel.getId());
        HotelDto newHotel = hotelService.updateHotel(hotel);
        return  new ResponseEntity<>(newHotel, HttpStatus.OK);
    }

    @DeleteMapping("/{hotelId)")
    ResponseEntity<String> deleteHotel (@PathVariable Long hoteId){
        log.info("Attempted to delete a hotel with id : "+ hoteId);
        hotelService.deleteHotelById(hoteId);
        return  ResponseEntity.ok("Hotel deleted successfully");
    }

    @PatchMapping("/{hotelId)")
    ResponseEntity<String> activateHotel (@PathVariable Long hoteId){
        log.info("Attempted to activate a hotel with id : "+ hoteId);
        String message = hotelService.activateHotel(hoteId);
        return  ResponseEntity.ok(message);
    }
}
