package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.User;
import com.AirBnb.AirBnbClone.entities.enums.Gender;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class GuestDto{
    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private LocalDate createdAt;

}
