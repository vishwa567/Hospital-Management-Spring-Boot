package com.myproject.springsecurity.controller;

import com.myproject.springsecurity.dto.ResponseInsuranceDto;
import com.myproject.springsecurity.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    @GetMapping("/insurances")
    public ResponseEntity<List<ResponseInsuranceDto>> getListOfAllPatientsInsurance(
            @RequestParam(value="page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value="page", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(patientService.getAllInsurance(pageNumber, pageSize));
    }

}
