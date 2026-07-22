package com.rahul.dto;

import com.rahul.entities.Role;
import lombok.Data;

@Data
public class UserDTO {

    private Long userId;
    private String name;
    private String email;
    private String phone;
    private Role role;

}
