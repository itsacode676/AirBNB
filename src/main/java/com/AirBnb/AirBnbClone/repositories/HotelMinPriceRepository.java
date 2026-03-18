package com.AirBnb.AirBnbClone.repositories;

import com.AirBnb.AirBnbClone.dto.HotelMinPriceDto;
import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.HotelMinPrice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface HotelMinPriceRepository extends JpaRepository<HotelMinPrice,Long>{
    // NOTE: This query ensures search listing page data
    // In this  page there is no need to validate vacancy, and we just need show hotel and its minimum price on required date.
    // we check vacancy later while booking.
    // This table will store the mini price of all the hotels for 1year
    // We keep this updating as circumstances and other factors changes

    // This query ensures:
    // 1. Returns the data in form of HotelMinPriceDto
    // 2. Finds the matching hotels
    // 3. Returns the average price of all the dates

    @Query(
            """
                             SELECT new com.AirBnb.AirBnbClone.dto.HotelMinPriceDto(h.hotel,AVG(h.price)                                                               
                             FROM HotelMinPrice h
                             WHERE h.hotel.closed = FALSE
                                    AND h.date BETWEEN :checkInDate AND :checkOutDate
                                    AND h.hotel.city = :city
                              GROUP BY h.hotel
                    """
    )
    Page<HotelMinPriceDto> listHotels(LocalDate checkInDate, LocalDate checkOutDate, String city, int roomCount, Long days, Pageable pageable);

    Optional<HotelMinPrice> findByHotelAndDate(Hotel hotel, LocalDate date);
}
