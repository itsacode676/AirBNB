package com.AirBnb.AirBnbClone.repositories;

import com.AirBnb.AirBnbClone.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}