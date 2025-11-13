package com.myproject.springsecurity;

import com.myproject.springsecurity.entity.Appointment;
import com.myproject.springsecurity.service.AppointmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTest {

    @Autowired
    private AppointmentService appointmentService;


    @Test
    public void testCreateAppointment() {
        Appointment appointment = Appointment.builder().appointmentDateTime(LocalDateTime.of(2025, 11, 13, 12, 30)).reason("Fever").build();

        var newAppointment = appointmentService.createNewAppointment(appointment, 3L, 2L);
        System.out.println(newAppointment);
        System.out.println(appointmentService.reassignAppointmentToAnotherDoctor(appointment.getId(), 3L));
    }

}
