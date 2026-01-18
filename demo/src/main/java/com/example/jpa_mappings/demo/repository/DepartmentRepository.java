package com.example.jpa_mappings.demo.repository;

import com.example.jpa_mappings.demo.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}