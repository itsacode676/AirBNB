package com.AirBnb.AirBnbClone.repositories;
import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.Inventory;
import com.AirBnb.AirBnbClone.entities.Room;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    void deleteByRoom(Room room);

    // NOTE: In app, "room" refers to room type (AC, DELUXE, etc.)

    // This query ensures:
    // 1. The room type is not closed
    // 2. Enough rooms are available (totalCount - bookedCount >= roomCount)
    // 3. Inventory exists for all dates between checkInDate and checkOutDate
    // 4. The hotel is returned only if at least one such room type is available
    // 5. The same room type is continuously available from check-in to check out

    @Query(
            """
                             SELECT DISTINCT i.hotel
                             FROM Inventory i
                             WHERE i.closed = FALSE
                                    AND (i.totalCount - i.bookedCount) >= :roomCount
                                    AND i.date BETWEEN :checkInDate AND :checkOutDate
                                    AND i.city = :city
                              GROUP BY i.hotel ,i.room
                              HAVING COUNT(i.date) = :days
                    """
    )
    Page<Hotel> searchHotels(LocalDate checkInDate, LocalDate checkOutDate, String city, int roomCount, Long days, Pageable pageable);


    List<Inventory> findAllByHotelAndDateBetween(Hotel hotel, LocalDate startDate, LocalDate endDate);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(
            """
                  SELECT i FROM Inventory i
                  WHERE i.closed = FALSE
                          AND (i.totalCount - i.bookedCount - i.reservedCount) >= :roomsCount
                          AND i.date BETWEEN :checkInDate AND :checkOutDate
                          AND i.room.id = :roomId
             """
    )
    List<Inventory> findAllValidInventoryAndLock(Long roomId, LocalDate checkInDate, LocalDate checkOutDate, Integer roomsCount);
}