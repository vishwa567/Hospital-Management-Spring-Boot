package com.myproject.springsecurity.dto;

import com.myproject.springsecurity.entity.Appointment;
import com.myproject.springsecurity.entity.Insurance;
import com.myproject.springsecurity.entity.type.BloodGroupType;
import lombok.Data;

import java.time.LocalDate;
import java.util.Set;

@Data
public class ResponsePatientDto {

    private Long id;
    private String name;
    private String email;
    private String gender;
    private BloodGroupType bloodGroup;
    private LocalDate birthDate;

}
