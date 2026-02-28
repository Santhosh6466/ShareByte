package com.Project.ShareByte.DTOS;

import lombok.Data;

@Data
public class RegisterInitiateDTO {
    private String username;
    private String password;
    private String email;
}