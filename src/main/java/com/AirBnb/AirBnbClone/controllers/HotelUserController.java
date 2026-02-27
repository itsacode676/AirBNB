package com.AirBnb.AirBnbClone.controllers;

import com.AirBnb.AirBnbClone.dto.HotelDto;
import com.AirBnb.AirBnbClone.dto.HotelInfoDto;
import com.AirBnb.AirBnbClone.dto.SearchRequest;
import com.AirBnb.AirBnbClone.services.HotelService;
import com.AirBnb.AirBnbClone.services.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/hotels")
public class HotelUserController {
    private final InventoryService inventoryService;
    private final HotelService hotelService;
    @PostMapping("/search")
    ResponseEntity<Page<HotelDto>> searchHotels(@RequestBody SearchRequest searchRequest){
        Page<HotelDto> page = inventoryService.searchHotelsFromInventory(searchRequest);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{hotelId}/hotelInfo")
    ResponseEntity<HotelInfoDto> getHotelInfo(@PathVariable Long hotelId){
        HotelInfoDto hotelInfoDto = hotelService.getHotelInfoById(hotelId);
        return ResponseEntity.ok(hotelInfoDto);
    }
}
