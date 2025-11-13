package com.myproject.springsecurity;

import com.myproject.springsecurity.entity.Patient;
import com.myproject.springsecurity.entity.type.BloodGroupType;
import com.myproject.springsecurity.repository.PatientRepository;
import com.myproject.springsecurity.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@RequiredArgsConstructor
public class PatientTest {

    @Autowired
    private PatientService patientService;

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void addPatientData() {
        Patient patient = Patient.builder()
                .email("vishwas@gmail.com")
                .birthDate(LocalDate.of(2004, 12, 7))
                .bloodGroup(BloodGroupType.A_POSITIVE)
                .name("Vishwas")
                .gender("Male")
                .build();

        System.out.println(patientService.addPatientIntoDb(patient));

    }


    @Test
    public void getAllPatients() {
        // Not sufficient way
        // Because it runs multiple query to get each query if 5 records then 5 queries
//        List<Patient> patientList = patientRepository.findAll();
        List<Patient> patientList = patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);

    }



}
