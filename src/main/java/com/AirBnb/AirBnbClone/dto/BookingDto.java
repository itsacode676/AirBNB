package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.Room;
import com.AirBnb.AirBnbClone.entities.User;
import com.AirBnb.AirBnbClone.entities.enums.BookingStatus;
import lombok.*;

import java.time.LocalDate;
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
    private BookingStatus status;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private PaymentDto paymentId;
    private Set<GuestDto> guests;

}
