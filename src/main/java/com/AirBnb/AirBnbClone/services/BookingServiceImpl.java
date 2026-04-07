package com.AirBnb.AirBnbClone.services;
import com.AirBnb.AirBnbClone.dto.BookingDto;
import com.AirBnb.AirBnbClone.dto.BookingRequest;
import com.AirBnb.AirBnbClone.dto.GuestDto;
import com.AirBnb.AirBnbClone.entities.*;
import com.AirBnb.AirBnbClone.entities.enums.BookingStatus;
import com.AirBnb.AirBnbClone.exceptions.ResourceNotFound;
import com.AirBnb.AirBnbClone.repositories.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@Slf4j
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService{
    final private BookingRepository bookingRepository;
    final private HotelRepository hotelRepository;

    final private RoomRepository roomRepository;

    final private InventoryRepository inventoryRepository;

    final private ModelMapper modelMapper;

    final private GuestRepository guestRepository;
    @Override
    @Transactional
    public BookingDto initBooking(BookingRequest bookingRequest) {
        Hotel hotel = hotelRepository.findById(bookingRequest.getHotelId()).orElseThrow(
                () -> new ResourceNotFound("No hotel with this id exists : "+bookingRequest.getHotelId())
        );
        Room room = roomRepository.findById(bookingRequest.getRoomId()).orElseThrow(
                () -> new ResourceNotFound("No room with this id exists : "+bookingRequest.getHotelId())
        );

        List<Inventory> inventories = inventoryRepository.findAllValidInventoryAndLock(bookingRequest.getRoomId(),
                bookingRequest.getCheckInDate(),bookingRequest.getCheckOutDate(),bookingRequest.getRoomsCount());

        long totalDays = bookingRequest.getCheckOutDate().toEpochDay()
                - bookingRequest.getCheckInDate().toEpochDay() + 1;

        if(inventories.size() != totalDays){
            throw new IllegalStateException("Room is not available now");
        }
        BigDecimal price = BigDecimal.ZERO ;
        for(Inventory inventory : inventories){
            inventory.setReservedCount(inventory.getReservedCount()+bookingRequest.getRoomsCount());
            price.add(inventory.getPrice()).multiply(BigDecimal.valueOf(bookingRequest.getRoomsCount()));
        }

        Booking booking = Booking.builder()
                .bookingStatus(BookingStatus.RESERVED)
                .user(getCurrentUser()) // TODO : When we add Spring Security we will fetch loggedIn user from Security Context
                .checkInDate(bookingRequest.getCheckInDate())
                .checkOutDate(bookingRequest.getCheckOutDate())
                .room(room)
                .hotel(hotel)
                .amount(price) // TODO:Need to be updated with better price logic
                .build();
        bookingRepository.save(booking);
        return modelMapper.map(booking,BookingDto.class);
    }

    @Override
    public BookingDto addGuestsInBooking(Long bookingId , List<GuestDto> guests) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(
                () -> new ResourceNotFound("No hotel with this id exists : "+bookingId)
        );

        if(hasBookingExpired(booking)){
            throw new IllegalStateException("Booking is expired");
        }

        if(booking.getBookingStatus() != BookingStatus.RESERVED){
            throw new IllegalStateException("Booking is in invalid State");
        }

        for(GuestDto guestDto : guests){
            Guest guest = modelMapper.map(guestDto,Guest.class);
            guest.setUser(getCurrentUser());
            guestRepository.save(guest);
            booking.getGuests().add(guest);
        }

        booking.setStatus(BookingStatus.GUEST_ADDED);
        bookingRepository.save(booking);

        return modelMapper.map(booking,BookingDto.class);

    }

    private boolean hasBookingExpired(Booking booking){
        return booking.getCreatedAt().plusMinutes(10).isBefore(LocalDateTime.now());
    }

    private User getCurrentUser(){
        return new User(); // TODO : When we add Spring Security we will fetch loggedIn user from Security Context
    }
}
