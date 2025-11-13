package com.myproject.springsecurity.service;


import com.myproject.springsecurity.dto.ResponseAppointmentDto;
import com.myproject.springsecurity.entity.Appointment;
import com.myproject.springsecurity.entity.Doctor;
import com.myproject.springsecurity.entity.Patient;
import com.myproject.springsecurity.repository.AppointmentRepository;
import com.myproject.springsecurity.repository.DoctorRepository;
import com.myproject.springsecurity.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;


    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        patient.getAppointments().add(appointment); // Maintain bidirectional


        appointmentRepository.save(appointment);

        return appointment;

    }


    @Transactional
    public Appointment reassignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);
        return appointment;
    }


    public List<ResponseAppointmentDto> getListOfAppointmentsOfDoctor(Integer pageNumber, Integer pageSize) {
        return appointmentRepository
                .findAll(PageRequest.of(pageNumber, pageSize))
                .getContent()
                .stream()
                .map(a -> modelMapper.map(a, ResponseAppointmentDto.class))
                .collect(Collectors.toList());
    }
}

