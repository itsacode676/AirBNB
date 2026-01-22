package com.AirBnb.AirBnbClone.repositories;

import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}