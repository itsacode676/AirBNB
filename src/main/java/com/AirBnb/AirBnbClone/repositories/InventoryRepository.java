package com.AirBnb.AirBnbClone.repositories;
import com.AirBnb.AirBnbClone.entities.Inventory;
import com.AirBnb.AirBnbClone.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    void deleteByRoom(Room room);
}