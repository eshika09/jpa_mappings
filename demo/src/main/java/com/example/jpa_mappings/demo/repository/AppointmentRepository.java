package com.example.jpa_mappings.demo.repository;

import com.example.jpa_mappings.demo.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}