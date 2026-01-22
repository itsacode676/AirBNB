package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.entities.Room;

public interface InventoryService {
    void initInventoryForAYear(Room room);

    void deleteAllInventories(Room room);

}
