package com.AirBnb.AirBnbClone.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class SearchRequest {
    private int page = 0;
    private int pageSize = 10;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    private int roomCount;
    private String city;
}
