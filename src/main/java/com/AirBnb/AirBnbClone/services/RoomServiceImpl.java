package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.dto.RoomDto;
import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.Room;
import com.AirBnb.AirBnbClone.exceptions.ResourceNotFound;
import com.AirBnb.AirBnbClone.repositories.HotelRepository;
import com.AirBnb.AirBnbClone.repositories.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService{
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;
    private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;
    @Override
    public RoomDto createRoom(Long hotelId, RoomDto room) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFound(String.format("No hotel with hotel id : %d",hotelId))
        );
        Room newRoom = modelMapper.map(room,Room.class);
        newRoom.setHotel(hotel);
        roomRepository.save(newRoom);
        // Create inventory for the room
        if(hotel.getActive())
            inventoryService.initInventoryForAYear(newRoom);
        return modelMapper.map(newRoom,RoomDto.class);
    }

    @Override
    public List<RoomDto> getAllRoomsInHotel(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFound(String.format("No hotel with hotel id : %d",hotelId))
        );
        ArrayList<RoomDto> allRooms = new ArrayList<>();
        for(Room room : hotel.getRooms()){
            allRooms.add(modelMapper.map(room,RoomDto.class));
        }
        return allRooms;
    }

    @Override
    public RoomDto getRoomById(Long roomId) {
        Room room = roomRepository.findById(roomId).orElseThrow(()->
                new ResourceNotFound("No room exists by id : "+roomId)
        );
        return modelMapper.map(room,RoomDto.class);
    }

    @Override
    @Transactional
    public RoomDto deleteRoomById(Long roomId) {
        Room room = roomRepository.findById(roomId).orElseThrow(()->
                new ResourceNotFound("No room exists by id : "+roomId)
        );
        inventoryService.deleteAllInventories(room);
        roomRepository.delete(room);
        return modelMapper.map(room , RoomDto.class);
    }
}
