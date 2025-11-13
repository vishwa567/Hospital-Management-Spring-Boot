package com.myproject.springsecurity.repository;

import com.myproject.springsecurity.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}