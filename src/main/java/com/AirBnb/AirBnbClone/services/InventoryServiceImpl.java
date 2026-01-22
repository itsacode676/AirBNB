package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.entities.Inventory;
import com.AirBnb.AirBnbClone.entities.Room;
import com.AirBnb.AirBnbClone.repositories.InventoryRepository;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService{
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

    public void deleteAllInventories(Room room) {
        inventoryRepository.deleteByRoom(room);
    }
}
