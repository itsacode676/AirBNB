package com.AirBnb.AirBnbClone.repositories;

import com.AirBnb.AirBnbClone.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}