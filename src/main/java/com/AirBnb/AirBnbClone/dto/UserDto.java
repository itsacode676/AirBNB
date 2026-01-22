package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.enums.Role;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String password;
    List<Role> roles;
}
