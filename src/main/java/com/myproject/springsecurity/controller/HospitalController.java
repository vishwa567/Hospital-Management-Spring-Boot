package com.myproject.springsecurity.controller;

import com.myproject.springsecurity.dto.ResponseDoctorDto;
import com.myproject.springsecurity.entity.Doctor;
import com.myproject.springsecurity.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/hospitals")
public class HospitalController {

    private final DoctorService doctorService;

    @GetMapping("/doctors")
    public ResponseEntity<List<ResponseDoctorDto>> getListOfAllHospitalDoctors(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(doctorService.getListOfAllHospitalDoctors(pageNumber, pageSize));
    }

}
