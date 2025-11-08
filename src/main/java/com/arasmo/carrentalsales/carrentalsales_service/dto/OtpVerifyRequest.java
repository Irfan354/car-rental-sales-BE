package com.arasmo.carrentalsales.carrentalsales_service.dto;

import lombok.Data;

@Data
public class OtpVerifyRequest {
    private String mobile;
    private String otp;
    private String email;

}
