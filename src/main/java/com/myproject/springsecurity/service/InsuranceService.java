package com.myproject.springsecurity.service;

import com.myproject.springsecurity.entity.Insurance;
import com.myproject.springsecurity.entity.Patient;
import com.myproject.springsecurity.repository.InsuranceRepository;
import com.myproject.springsecurity.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("No such patient exist: " + patientId));

        patient.setInsurance(insurance);
        insurance.setPatient(patient); // for maintain bidirectional
        return patient;
    }

    @Transactional
    public Patient disassociatePatientInsurance(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);

        return patient;
    }


}
