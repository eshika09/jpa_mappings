package com.example.jpa_mappings.demo.repository;

import com.example.jpa_mappings.demo.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}