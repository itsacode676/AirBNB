package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.dto.RoomDto;

import java.util.List;

public interface RoomService {
    RoomDto createRoom(Long hotelId , RoomDto room);

    List<RoomDto> getAllRoomsInHotel(Long hotelId);

    RoomDto getRoomById(Long roomId);

    RoomDto deleteRoomById(Long roomId);
}
