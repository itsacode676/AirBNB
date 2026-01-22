package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.Hotel;
import com.AirBnb.AirBnbClone.entities.Room;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class InventoryDto {
    private Long id;
    private Hotel hotel;
    private Room room;
    private LocalDate date;
    private Integer bookedCount;
    private Integer totalCount;
    private Boolean closed;
    private BigDecimal price ;
    private BigDecimal surgeFactor;
    private String city;

}
