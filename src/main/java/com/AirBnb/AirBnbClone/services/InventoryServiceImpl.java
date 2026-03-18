package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.dto.HotelDto;
import com.AirBnb.AirBnbClone.dto.SearchRequest;
import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.Inventory;
import com.AirBnb.AirBnbClone.entities.Room;
import com.AirBnb.AirBnbClone.repositories.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;


@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService{

    final private ModelMapper modelMapper;
    final private InventoryRepository inventoryRepository;
    @Override
    public void initInventoryForAYear(Room room) {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusYears(1);
        for(;!today.isAfter(endDate);today =today.plusDays(1)){
            Inventory inventory = Inventory.builder()
                    .date(today)
                    .hotel(room.getHotel())
                    .price(room.getBasePrice())
                    .city(room.getHotel().getCity())
                    .bookedCount(0)
                    .surgeFactor(BigDecimal.ONE)
                    .room(room)
                    .totalCount(room.getTotalCount())
                    .closed(false)
                    .build();
            inventoryRepository.save(inventory);
        }
    }

    @Override
    public void deleteAllInventories(Room room) {
        inventoryRepository.deleteByRoom(room);
    }



    @Override
    public Page<HotelDto> searchHotelsFromInventory(SearchRequest searchRequest) {
        Long days = searchRequest.getCheckOutDate().toEpochDay() - searchRequest.getCheckInDate().toEpochDay();
        Pageable pageable = PageRequest.of(searchRequest.getPage(),searchRequest.getPageSize());
        Page<Hotel> page = inventoryRepository.searchHotels(searchRequest.getCheckInDate(),searchRequest.getCheckOutDate(),searchRequest.getCity(),searchRequest.getRoomCount(),days,pageable);
        return page.map((hotel) ->modelMapper.map(hotel,HotelDto.class));
    }


}
