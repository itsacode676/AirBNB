package com.AirBnb.AirBnbClone.repositories;

import com.AirBnb.AirBnbClone.entities.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}