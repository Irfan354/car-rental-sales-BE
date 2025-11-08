package com.arasmo.carrentalsales.carrentalsales_service.dto;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class HosterDocumentsRequest {
    private MultipartFile aadharFrontPic;
    private MultipartFile aadharBackPic;
    private MultipartFile pancardPic;
    private MultipartFile profilePic;

}
