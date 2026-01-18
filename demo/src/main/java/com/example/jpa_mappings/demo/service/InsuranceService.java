package com.example.jpa_mappings.demo.service;

import com.example.jpa_mappings.demo.entity.Insurance;
import com.example.jpa_mappings.demo.entity.Patient;
import com.example.jpa_mappings.demo.repository.InsuranceRepository;
import com.example.jpa_mappings.demo.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId){
        System.out.println("Insurance before save: " + insurance.getId());

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()->new RuntimeException("Patient not found"));

        patient.setInsurance(insurance);
        insurance.setPatient(patient);

        System.out.println("Insurance after setting: " + insurance.getId());

        // IMPORTANT: NOT calling save

        return patient;
    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patientId){
        Patient patient=patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
        return patient;
    }
}
