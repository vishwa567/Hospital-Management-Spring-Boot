package com.myproject.springsecurity.controller;


import com.myproject.springsecurity.dto.ResponseAppointmentDto;
import com.myproject.springsecurity.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final AppointmentService appointmentService;

    @GetMapping("/appointments")
    public ResponseEntity<List<ResponseAppointmentDto>> getListOfAppointmentsOfDoctor(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {

        return ResponseEntity.ok(appointmentService.getListOfAppointmentsOfDoctor(pageNumber, pageSize));
    }

}
