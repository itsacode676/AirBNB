package com.AirBnb.AirBnbClone.repositories;

import com.AirBnb.AirBnbClone.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}