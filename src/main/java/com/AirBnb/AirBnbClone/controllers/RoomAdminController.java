package com.AirBnb.AirBnbClone.controllers;

import com.AirBnb.AirBnbClone.dto.RoomDto;
import com.AirBnb.AirBnbClone.services.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin/hotels/{hotelId}/rooms")
@RestController
@RequiredArgsConstructor
@Slf4j
public class RoomAdminController {
    private final RoomService roomService;
    @PostMapping
    ResponseEntity<RoomDto> createRoom (@PathVariable Long hotelId, @RequestBody RoomDto room){
        RoomDto createdRoom = roomService.createRoom(hotelId,room);
        return new ResponseEntity<>(createdRoom,HttpStatus.CREATED);
    }

    @GetMapping
    ResponseEntity<List<RoomDto>> getAllRooms (@PathVariable Long hotelId){
        List<RoomDto> allRooms = roomService.getAllRoomsInHotel(hotelId);
        return new ResponseEntity<>(allRooms,HttpStatus.FOUND);
    }

    @GetMapping
    ResponseEntity<RoomDto> getRoom(@RequestBody Long roomId){
        RoomDto gotRoom = roomService.getRoomById(roomId);
        return ResponseEntity.ok(gotRoom);
    }

    @DeleteMapping
    ResponseEntity<String> deleteRoom(@RequestBody Long roomId){
        roomService.deleteRoomById(roomId);
        return ResponseEntity.ok("Deleted the room with id : "+roomId);
    }
}
