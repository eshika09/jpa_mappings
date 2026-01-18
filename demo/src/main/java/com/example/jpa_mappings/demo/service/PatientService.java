package com.example.jpa_mappings.demo.service;

import com.example.jpa_mappings.demo.entity.Patient;
import com.example.jpa_mappings.demo.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService{
    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getPatients(){
//        List<Patient> patient=patientRepository.findAll();
        List<Patient> patient=patientRepository.findAllPatientsWithAppointments();
        return patient;
    }
}
