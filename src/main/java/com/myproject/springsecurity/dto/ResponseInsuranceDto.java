package com.myproject.springsecurity.dto;

import com.myproject.springsecurity.entity.Patient;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ResponseInsuranceDto {

    private Long id;
    private String policyNumber;
    private String provider;
    private LocalDate validTill;


}
