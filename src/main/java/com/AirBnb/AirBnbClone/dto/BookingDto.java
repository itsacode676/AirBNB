package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.Guest;
import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.Room;
import com.AirBnb.AirBnbClone.entities.User;
import com.AirBnb.AirBnbClone.entities.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@NoArgsConstructor
@Getter
@Setter
public class BookingDto {

    private Long id;


    private Hotel hotel;

    private Room room;


    private User user;

    private Boolean closed;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private BookingStatus status;

    private LocalDate checkInDate;

    private LocalDate checkOutDate;


    private BookingStatus bookingStatus;

    private BigDecimal amount ;

    private Set<Guest> guests;

}
