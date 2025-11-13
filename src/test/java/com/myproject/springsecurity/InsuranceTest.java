package com.myproject.springsecurity;

import com.myproject.springsecurity.entity.Insurance;
import com.myproject.springsecurity.entity.Patient;
import com.myproject.springsecurity.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;


    @Test
    public void testInsurance() {
        Insurance insurance = Insurance.builder().policyNumber("InsId_1213").provider("HDFC").validTill(LocalDate.of(2026, 12, 20)).build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
//        System.out.println(patient);
        System.out.println(insuranceService.disassociatePatientInsurance(patient.getId()));
    }


}
