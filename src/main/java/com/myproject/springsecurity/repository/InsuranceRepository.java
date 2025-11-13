package com.myproject.springsecurity.repository;

import com.myproject.springsecurity.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}