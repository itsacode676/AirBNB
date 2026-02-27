package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.dto.HotelDto;
import com.AirBnb.AirBnbClone.dto.SearchRequest;
import com.AirBnb.AirBnbClone.entities.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {
    void initInventoryForAYear(Room room);

    void deleteAllInventories(Room room);

    Page<HotelDto> searchHotelsFromInventory(SearchRequest searchRequest);

}
