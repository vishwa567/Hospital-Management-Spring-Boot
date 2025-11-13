package com.myproject.springsecurity.dto;

import com.myproject.springsecurity.entity.Appointment;
import com.myproject.springsecurity.entity.Department;
import lombok.Data;

import java.util.Set;

@Data
public class ResponseDoctorDto {


    private Long id;
    private String name;
    private String Specialization;
    private String email;


}
