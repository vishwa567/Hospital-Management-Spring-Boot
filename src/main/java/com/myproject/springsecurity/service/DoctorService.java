package com.myproject.springsecurity.service;

import com.myproject.springsecurity.dto.ResponseDoctorDto;
import com.myproject.springsecurity.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;


    public List<ResponseDoctorDto> getListOfAllHospitalDoctors(Integer pageNumber, Integer pageSize) {
        return doctorRepository
                .findAll(PageRequest.of(pageNumber, pageSize))
                .getContent()
                .stream()
                .map(d -> modelMapper.map(d, ResponseDoctorDto.class))
                .collect(Collectors.toList());
    }

}
