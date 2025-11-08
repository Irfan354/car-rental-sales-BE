package com.arasmo.carrentalsales.carrentalsales_service.dto;

import com.arasmo.carrentalsales.carrentalsales_service.enums.ApprovalStatus;
import com.arasmo.carrentalsales.carrentalsales_service.enums.HosterStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class HosterStatusRequest {

    private ApprovalStatus approvalStatus;
    private HosterStatus hosterStatus;
    private String validationNotes;
}
