package com.AirBnb.AirBnbClone.services;

import com.AirBnb.AirBnbClone.dto.HotelDto;
import com.AirBnb.AirBnbClone.dto.HotelInfoDto;
import com.AirBnb.AirBnbClone.dto.RoomDto;
import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.Room;
import com.AirBnb.AirBnbClone.exceptions.DataAlreadyExists;
import com.AirBnb.AirBnbClone.exceptions.ResourceNotFound;
import com.AirBnb.AirBnbClone.repositories.HotelRepository;
import com.AirBnb.AirBnbClone.repositories.InventoryRepository;
import com.AirBnb.AirBnbClone.repositories.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.asm.IModelFilter;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelService{
    private final RoomService roomService;
    final private HotelRepository hotelRepository;
    final private InventoryService inventoryService;
    final private ModelMapper mapper;
    @Override
    public HotelDto createHotel(HotelDto hotel) {
        log.info("Creating hotel with id : ",hotel.getId());
        Optional<Hotel> data = hotelRepository.findById(hotel.getId());
        if(data.isPresent()){
            throw new DataAlreadyExists("Hotel is already registered");
        }
        Hotel newHotel = mapper.map(hotel,Hotel.class);
        Hotel savedHotel = hotelRepository.save(newHotel);
        return mapper.map(savedHotel,HotelDto.class);
    }


    @Override
    public HotelDto getHotelById(Long id) {
        Optional<Hotel> data = hotelRepository.findById(id);
        if(data.isEmpty()){
            throw new ResourceNotFound("Hotel with id is not present");
        }
        HotelDto hotelDto = mapper.map(data.get(),HotelDto.class);
        return hotelDto;
    }


    @Override
    public HotelDto updateHotel(HotelDto hotel) {
        Optional<Hotel> data = hotelRepository.findById(hotel.getId());
        if(data.isEmpty()){
            throw new ResourceNotFound("Hotel is not present to update");
        }
        Hotel toUpdate = mapper.map(hotel,Hotel.class);
        Hotel updated = hotelRepository.save(toUpdate);
        return mapper.map(updated,HotelDto.class);
    }

    @Override
    public void deleteHotelById(Long id) {
        Optional<Hotel> data = hotelRepository.findById(id);
        if(data.isEmpty()){
            throw new ResourceNotFound("Hotel with id is not present");
        }
        for(Room room : data.get().getRooms()){
            roomService.deleteRoomById(room.getId());
        }
        hotelRepository.deleteById(id);
    }

    @Override
    @Transactional
    public String activateHotel(Long id) {
        Optional<Hotel> data = hotelRepository.findById(id);
        if(data.isEmpty()){
            throw new ResourceNotFound("Hotel with id is not present");
        }
        Hotel hotel = data.get();
        hotel.setActive(true);
        hotelRepository.save(hotel);
        // assuming that admin do it once for any hotel
        for(Room room : hotel.getRooms()){
            inventoryService.initInventoryForAYear(room);
        }
        return "Hotel activated and inventory created";
    }

    @Override
    public HotelInfoDto getHotelInfoById(Long hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(
                () -> new ResourceNotFound("Hotel with this id dose not exists")
        );
        List<Room> rooms = hotel.getRooms();
        HotelDto hotelDto = mapper.map(hotel,HotelDto.class);
        List<RoomDto> roomDtos = rooms.stream().map((room) -> mapper.map(room,RoomDto.class)).toList();
        return new HotelInfoDto(roomDtos,hotelDto);
    }
}
