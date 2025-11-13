package com.myproject.springsecurity.controller;

import com.myproject.springsecurity.dto.ResponsePatientDto;
import com.myproject.springsecurity.entity.Patient;
import com.myproject.springsecurity.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Pageable;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/admin")
public class AdminController {

    private final PatientService patientService;

    @GetMapping("/patients")
    public ResponseEntity<List<ResponsePatientDto>> getAllPatients(
            @RequestParam(value="page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value="page", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(patientService.getAllPatients(pageNumber, pageSize));
    }

}
