package com.example.jpa_mappings.demo.repository;

import com.example.jpa_mappings.demo.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}