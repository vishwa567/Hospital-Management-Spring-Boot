package com.myproject.springsecurity.repository;

import com.myproject.springsecurity.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}