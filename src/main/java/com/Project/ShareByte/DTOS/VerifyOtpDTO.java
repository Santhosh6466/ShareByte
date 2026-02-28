package com.Project.ShareByte.DTOS;

import lombok.Data;

@Data
public class VerifyOtpDTO {
    private String email;
    private String otp;
}