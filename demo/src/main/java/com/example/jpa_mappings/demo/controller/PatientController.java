package com.example.jpa_mappings.demo.controller;

import com.example.jpa_mappings.demo.entity.Insurance;
import com.example.jpa_mappings.demo.entity.Patient;
import com.example.jpa_mappings.demo.service.InsuranceService;
import com.example.jpa_mappings.demo.service.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
@AllArgsConstructor
public class PatientController {
    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private PatientService patientService;

    @PostMapping("/{patientId}/assign-insurance")
    public Patient assignInsurance(@PathVariable Long patientId, @RequestBody Insurance insuranceRequest){
        return insuranceService.assignInsuranceToPatient(insuranceRequest, patientId);
    }

    @PutMapping("/disassociate/{patientId}")
    public Patient disassociateInsuranceFromPatient(@PathVariable Long patientId){
        return insuranceService.disassociateInsuranceFromPatient(patientId);
    }
    @GetMapping("/findAllPatients")
    public List<Patient> getPatients(){
        return patientService.getPatients();
    }
}
