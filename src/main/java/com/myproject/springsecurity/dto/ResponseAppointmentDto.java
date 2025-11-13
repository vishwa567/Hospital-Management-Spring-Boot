package com.myproject.springsecurity.dto;

import com.myproject.springsecurity.entity.Doctor;
import com.myproject.springsecurity.entity.Patient;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResponseAppointmentDto {

    private Long id;
    private LocalDateTime appointmentDateTime;
    private String reason;

}
