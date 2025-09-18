package com.salsatechnology.userbackend.dto;

public class UserDTO {
    public String name;
    public String email;

    public UserDTO() {
    }

    public UserDTO(String n, String e) {
        name = n;
        email = e;
    }
}
