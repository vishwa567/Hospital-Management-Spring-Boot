package com.myproject.springsecurity.service;

import com.myproject.springsecurity.dto.ResponseInsuranceDto;
import com.myproject.springsecurity.dto.ResponsePatientDto;
import com.myproject.springsecurity.entity.Patient;
import com.myproject.springsecurity.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final ModelMapper modelMapper;

    public Patient addPatientIntoDb(Patient patient) {
        patientRepository.save(patient);
        return patient;
    }

    public List<ResponsePatientDto> getAllPatients(Integer pageNumber, Integer pageSize) {
        PageRequest pageable = PageRequest.of(pageNumber, pageSize);
        return patientRepository
                .findAll(pageable)
                .getContent()
                .stream()
                .map(p -> modelMapper.map(p, ResponsePatientDto.class))
                .collect(Collectors.toList());
    }

    public List<ResponseInsuranceDto> getAllInsurance(Integer pageNumber, Integer pageSize) {
        return patientRepository
                .findAll(PageRequest.of(pageNumber, pageSize))
                .getContent()
                .stream()
                .map(i -> modelMapper.map(i, ResponseInsuranceDto.class))
                .collect(Collectors.toList());
    }
}
